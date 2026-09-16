package com.webstore.products;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /* Get all products */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /* Get product by id. Throw error if id does not exist */
    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product does not exist"));
    }

    /* Get products by category */
    public List<Product> getProductsByCategoryId(Integer categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    /* Get products by supplier */
    public List<Product> getProductsBySupplierId(Integer supplierId) {
        return productRepository.findBySupplierId(supplierId);
    }

    /** Get products by stock quantity
     * @param stockQuantity quantity of the stock quantity to compare against
     * @param operator the comparison operator, lt (lesser than <), gt (greater than >)
     * @return list of products matching the specified condition
     * */
    public List<Product> getProductsByStockQuantity(
            Integer stockQuantity,
            String operator) {
        return switch (operator) {
            case "lt" -> productRepository
                    .findByStockQuantityLessThan(stockQuantity);

            case "gt" -> productRepository
                    .findByStockQuantityGreaterThan(stockQuantity);

            default -> throw new IllegalArgumentException(
                    "Invalid operator: " + operator);
        };
    }

    /* Add new product */
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    /* Update product */
    public Product updateProduct(Integer id, Product product) {
        Product existingProduct = this.getProductById(id);

        // Update name, description, price and stock quantity
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(existingProduct);
    }

    /* Remove existing product */
    public void removeProduct(Integer id) {
        // Get product by id to check if it exists. If not, it throws an exception.
        this.getProductById(id);
        productRepository.deleteById(id);
    }


}

