package org.ecommerce.productcatalogservice.services;

import org.ecommerce.productcatalogservice.exceptions.ProductNotFoundException;
import org.ecommerce.productcatalogservice.models.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductAiDescriptionServiceImpl implements ProductAiDescriptionService {
    private ProductService productService;
    private AiService aiService;

    public ProductAiDescriptionServiceImpl(ProductService productService, AiService aiService) {
        this.productService = productService;
        this.aiService = aiService;
    }

    @Override
    public String generateProductDescription(Long productId) throws ProductNotFoundException {

        // Fetch product
        Product product = productService.getSingleProduct(productId);

        // Prepare prompt
        String prompt = """
                You are an ecommerce product description writer.
                Answer only the questions related to only the product details
                for any off - topic things simply reply politely
                that you are an eccommerce shopping helper and cant help with other things
                
                Generate an attractive description using
                the following product information:
                
                Product Name: %s
                Category: %s
                Price: %s
                Existing Description: %s
                
                Do not invent features or specifications.
                Only use the information provided.
                """.formatted(
                product.getTitle(),
                product.getCategory(),
                product.getPrice(),
                product.getDescription()
        );

        // Generate AI description
        return aiService.generateResponse(prompt);
    }

    @Override
    public String generateProductDescription(Long productId, String prompt) throws ProductNotFoundException {
        // Fetch product
        Product product = productService.getSingleProduct(productId);

        // Prepare prompt
        String finalPrompt = """
                You are an ecommerce product description writer.
                Answer only the questions related to only the product details
                for any off - topic things simply reply politely
                that you are an eccommerce shopping helper and cant help with other things
                Answer the question using following context:
                Question : %s
                
                Product Name: %s
                Category: %s
                Price: %s
                Existing Description: %s
                
                Do not invent features or specifications.
                Only use the information provided.
                """.formatted(
                prompt,
                product.getTitle(),
                product.getCategory(),
                product.getPrice(),
                product.getDescription()
        );

        // Generate AI description
        return aiService.generateResponse(finalPrompt);
    }
}
