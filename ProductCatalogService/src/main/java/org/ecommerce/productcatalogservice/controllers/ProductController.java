package org.ecommerce.productcatalogservice.controllers;

import lombok.Getter;
import lombok.Setter;
import org.ecommerce.productcatalogservice.Commons.AuthCommons;
import org.ecommerce.productcatalogservice.exceptions.ProductNotFoundException;
import org.ecommerce.productcatalogservice.models.Product;
import org.ecommerce.productcatalogservice.services.ProductAiDescriptionService;
import org.ecommerce.productcatalogservice.services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@Setter
@RestController
@RequestMapping("/products")
public class ProductController {
    ProductService productService;
    ProductAiDescriptionService productAiDescriptionService;

    public ProductController(ProductService productService, ProductAiDescriptionService productAiDescriptionService) {
        this.productService = productService;
        this.productAiDescriptionService = productAiDescriptionService;
    }
//
//    public ProductController(IProductService productService) {
//        this.productService = productService;
//    }

//    @GetMapping("{id}")
//    public Product getSingleProduct(@PathVariable("id") Long productId) throws ProductNotFoundException {
////        return productService.getSingleProduct(productId);
////        If some exception occurs we need a diff datatype to return
////        with Porudct and http status code
////        try{
////            Product product = productService.getSingleProduct(productId);
////
////            return new ResponseEntity<>(
////                    product,
////                    HttpStatus.OK
////            );
////        }
////        catch (RuntimeException e){
////            return new ResponseEntity<>(
////                    HttpStatus.INTERNAL_SERVER_ERROR
////            );
////        }
////        or you can handle via controlleraAdvice, where every controller's exception can be handled
////                just like a censor board
//           return productService.getSingleProduct(productId);
//
//    }


//     localhost:8080/products/1
    @GetMapping("/{productId}/{tokenValue}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("productId") Long productId, @PathVariable("tokenValue") String tokenValue) throws ProductNotFoundException {
        Product product = null;
        ResponseEntity<Product> responseEntity = null;
        if (AuthCommons.validateToken(tokenValue)) {
            product = productService.getSingleProduct(productId);
            responseEntity = new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            responseEntity = new ResponseEntity<>(product, HttpStatus.UNAUTHORIZED);
        }

        return responseEntity;
        // HTTPStatus Code - 200, 404, 403, 500, 429, ....
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("productId") Long productId) throws ProductNotFoundException {
        Product product = null;
        ResponseEntity<Product> responseEntity = null;

        product = productService.getSingleProduct(productId);
        responseEntity = new ResponseEntity<>(product, HttpStatus.OK);

        return responseEntity;
        // HTTPStatus Code - 200, 404, 403, 500, 429, ....
    }



    @GetMapping()
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    // localhost:8080/products
    @PostMapping()
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long productId, @RequestBody Product product) {
        return null;
    }

    @GetMapping("/{id}/ai/ai-description")
    public String getAiDescription(@PathVariable("id") Long productId) throws ProductNotFoundException {
        return productAiDescriptionService.generateProductDescription(productId);
    }

    @GetMapping("/{id}/ai/{prompt}")
    public String getAiDescription(@PathVariable("id") Long productId,@PathVariable("prompt") String prompt) throws ProductNotFoundException {
        return productAiDescriptionService.generateProductDescription(productId,prompt);
    }

    // http://localhost:8080/products/title/iphone
    @GetMapping("/title/{title}/{pageNumber}/{pageSize}")
    public Page<Product> getProductsByTitle(
            @PathVariable("title") String title,
            @PathVariable("pageNumber") int pageNumber,
            @PathVariable("pageSize") int pageSize) {

        return productService.getProductsByTitle(title, pageNumber, pageSize);
    }
}
