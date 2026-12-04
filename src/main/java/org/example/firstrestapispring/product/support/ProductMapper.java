package org.example.firstrestapispring.product.support;

import org.example.firstrestapispring.product.api.request.ProductRequest;
import org.example.firstrestapispring.product.api.request.UpdateProductRequest;
import org.example.firstrestapispring.product.api.response.ProductResponse;
import org.example.firstrestapispring.product.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest) {
        return new Product(productRequest.getName());
    }

    public Product toProduct(Product product, UpdateProductRequest updateProductRequest) {
        product.setName(updateProductRequest.getName());
        return product;
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}
