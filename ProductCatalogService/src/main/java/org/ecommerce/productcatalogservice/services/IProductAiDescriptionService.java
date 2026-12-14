package org.ecommerce.productcatalogservice.services;

import org.ecommerce.productcatalogservice.exceptions.ProductNotFoundException;

public interface IProductAiDescriptionService {
    String generateProductDescription(Long productId) throws ProductNotFoundException;;
    String generateProductDescription(Long productId,String prompt) throws ProductNotFoundException;;

}
