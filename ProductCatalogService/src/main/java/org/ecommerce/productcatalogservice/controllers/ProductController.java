package org.ecommerce.productcatalogservice.controllers;

import lombok.Getter;
import lombok.Setter;
import org.ecommerce.productcatalogservice.exceptions.ProductNotFoundException;
import org.ecommerce.productcatalogservice.models.Product;
import org.ecommerce.productcatalogservice.services.IProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@Setter
@RestController
@RequestMapping("/products")
public class ProductController {
    IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping("{id}")
    public Product getSingleProduct(@PathVariable("id") Long productId) throws ProductNotFoundException {
//        return productService.getSingleProduct(productId);
//        If some exception occurs we need a diff datatype to return
//        with Porudct and http status code
//        try{
//            Product product = productService.getSingleProduct(productId);
//
//            return new ResponseEntity<>(
//                    product,
//                    HttpStatus.OK
//            );
//        }
//        catch (RuntimeException e){
//            return new ResponseEntity<>(
//                    HttpStatus.INTERNAL_SERVER_ERROR
//            );
//        }
//        or you can handle via controlleraAdvice, where every controller's exception can be handled
//                just like a censor board
           return productService.getSingleProduct(productId);

    }

    @GetMapping()
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    // localhost:8080/products
    @PostMapping()
    public Product createProduct(@RequestBody Product product) {
        return null;
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long productId, @RequestBody Product product) {
        return null;
    }
}
