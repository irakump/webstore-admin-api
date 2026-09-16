package com.webstore.products;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductRepository repository, ProductService service) {
        this.repository = repository;
        this.productService = service;
    }

    /**
     * Gets either all products or products filtered by stock quantity
     * @param stockQuantity required only for filtering. The count for stock quantity
     * @param operator the operator for filtering. Lt = <, gt = >.
     * */
    @GetMapping("")
    public List<Product> getAllProducts(
        @RequestParam(required = false) Integer stockQuantity,
        @RequestParam(required = false) String operator) {

            if (stockQuantity != null && operator != null) {
                return productService.getProductsByStockQuantity(
                        stockQuantity, operator);
            }

        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategoryId(@PathVariable Integer categoryId) {
        return productService.getProductsByCategoryId(categoryId);
    }

    @GetMapping("/supplier/{supplierId}")
    public List<Product> getProductsBySupplierId(@PathVariable Integer supplierId) {
        return productService.getProductsBySupplierId(supplierId);
    }

    /* Add new product */
    @PostMapping("")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product createdProduct = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    /* Update product */
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    /* Remove product */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeProduct(@PathVariable Integer id) {
        productService.removeProduct(id);
        // Return 204 No Content
        return ResponseEntity.noContent().build();
    }

}
