package com.webstore.suppliers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService service) {
        this.supplierService = service;
    }

    /**
     * Gets all suppliers
     * @return a List of suppliers
     */
    @GetMapping("")
    public List<Supplier> getAllSuppliers() {
        return supplierService.getAllSuppliers();
    }

    /**
     * Gets supplier by id
     * @param id the ID of supplier to get
     * @return an HTTP response containing the supplier
     */
    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Integer id) {
        Supplier supplier = supplierService.getSupplierById(id);
        return ResponseEntity.ok(supplier);
    }

    /**
     * Creates a new supplier
     * @param supplier the Supplier entity with parameters name, contactName, phone and email
     * @return the created Supplier
     */
    @PostMapping("")
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier supplier) {
        Supplier createdSupplier = supplierService.addSupplier(supplier);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSupplier);
    }

    /**
     * Updates a supplier
     * @param id the ID of supplier to update
     * @param supplier a Supplier entity containing name, contactName, phone and email
     * @return updated Supplier entity
     */
    @PutMapping("/{id}")
    public Supplier updateSupplier(
            @PathVariable Integer id,
            @RequestBody Supplier supplier) {

        return supplierService.updateSupplier(id, supplier);
    }

    /**
     * Removes a supplier
     * @param id the ID of supplier to remove
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeSupplier(@PathVariable Integer id) {
        supplierService.removeSupplier(id);
        return ResponseEntity.noContent().build();
    }
}
