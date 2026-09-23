package com.webstore.productcategories;

import com.webstore.products.Product;
import com.webstore.products.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Category updateCategory(Integer id, Category category) {
        Category existingCategory = this.getCategoryById(id);

        // Update name and description, not id
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        return categoryRepository.save(existingCategory);
    }

    /* Removes category if no product belongs to it */
    public void removeCategory(Integer id) {
        this.getCategoryById(id);
        List<Product> products = productRepository.findByCategoryId(id);

        // Throw exception if category has products
        if (!products.isEmpty()) {
            throw new RuntimeException("Category cannot be removed since it has products");
        }

        categoryRepository.deleteById(id);
    }

}
