package org.ecommerce.productcatalogservice.services;

import org.ecommerce.productcatalogservice.exceptions.ProductNotFoundException;
import org.ecommerce.productcatalogservice.models.Category;
import org.ecommerce.productcatalogservice.models.Product;
import org.ecommerce.productcatalogservice.repositories.CategoryRepository;
import org.ecommerce.productcatalogservice.repositories.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service//("selfProductService")
@Primary
public class SelfProductService implements ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    private RedisTemplate<String, Object> redisTemplate;

    public SelfProductService(ProductRepository productRepository, CategoryRepository categoryRepository, RedisTemplate<String, Object> redisTemplate) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {

        //First check if the product with the Id is present in the cache or not.
        Product product = (Product) redisTemplate.opsForHash().get("PRODUCTS", "PRODUCT_" + productId);

        if (product != null) {
            //Cache HIT
            return product;
        }

        //Cache MISS
        Optional<Product> optionalProduct = productRepository.findById(productId);

        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException(productId);
        }

        product = optionalProduct.get();

        //Before returning the product, store it redis.
        redisTemplate.opsForHash().put("PRODUCTS", "PRODUCT_" + productId, product);

        return product;


    }

    @Override
    public Product createProduct(Product product) {
        //Validations.
//
//        if (product.getId() != null) {
//            Optional<Product> optionalProduct = productRepository.findById(product.getId());
//
//            if (optionalProduct.isEmpty()) {
//                throw new RuntimeException("Invalid Product");
//            }
//        }
        Category category = product.getCategory();

        Optional<Category> optionalCategory = categoryRepository.findByTitle(category.getTitle());

        if (optionalCategory.isEmpty()) {
            //Create a category
            Category savedCategory = categoryRepository.save(category);
            product.setCategory(savedCategory);
        }

        return productRepository.save(product);
    }

    @Override
    public Product replaceProduct(Long productId, Product product) {
        return null;
    }

    @Override
    public Page<Product> getProductsByTitle(String title, int pageNumber, int pageSize) {

        Sort sort = Sort.by(Sort.Direction.DESC, "price")
                .and(Sort.by(Sort.Direction.ASC, "title"));

        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sort);

        return productRepository.findByTitleContainsIgnoreCase(title, pageRequest);
    }
}