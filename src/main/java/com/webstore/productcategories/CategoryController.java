package com.webstore.productcategories;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService service) {
        this.categoryService = service;
    }

    /**
     * Gets all categories
     *
     * @return a list of categories
     */
    @GetMapping("")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    /**
     * Gets a category by id
     *
     * @param id the ID of the category to get
     * @return a HTTP response containing the requested category
     */
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Integer id) {
        Category category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    /**
     * Add new category
     *
     * @param category the new category to post. Needs to have name and description
     * @return Http status created 201
     */
    @PostMapping("")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        Category createdCategory = categoryService.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    /**
     * Update a category
     *
     * @param id the ID of category to be updated
     * @param category the category as JSON format with name and description
     *
     * @return updated category entity
     */
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Integer id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    /**
     * Remove a category
     * @param id the ID of category to be removed
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCategory(@PathVariable Integer id) {
        categoryService.removeCategory(id);
        return ResponseEntity.noContent().build();
    }
}
