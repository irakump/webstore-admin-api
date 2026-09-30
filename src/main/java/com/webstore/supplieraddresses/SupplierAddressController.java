package com.webstore.supplieraddresses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplieraddresses")
public class SupplierAddressController {

    private final SupplierAddressService supplierAddressService;

    public SupplierAddressController(SupplierAddressService service) {
        this.supplierAddressService = service;
    }

    /**
     * Gets supplierAddress by id
     * @param id the ID of supplier address to get
     * @return an HTTP response containing the supplier address
     */
    @GetMapping("/{id}")
    public ResponseEntity<SupplierAddress> getSupplierAddressById(@PathVariable Integer id) {
        SupplierAddress supplierAddress = supplierAddressService.getSupplierAddressById(id);
        return ResponseEntity.ok(supplierAddress);
    }

    /**
     * Gets all supplierAddresses of a supplier
     * @param supplierId the ID of supplier to get addresses
     * @return a List of supplierAddresses
     */
    @GetMapping("/supplier/{supplierId}")
    public List<SupplierAddress> getSupplierAddressesBySupplierId(@PathVariable Integer supplierId) {
        return supplierAddressService.getSupplierAddressesBySupplierId(supplierId);
    }

    /**
     * Creates a new supplier address
     * @param address the SupplierAddress entity with parameters supplierId,
     *                streetAddress, postalCode, city and country
     * @return the created SupplierAddress
     */
    @PostMapping("")
    public ResponseEntity<SupplierAddress> addSupplierAddress(
            @RequestBody SupplierAddress address) {

        SupplierAddress createdAddress = supplierAddressService.addSupplierAddress(address);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAddress);
    }

    /**
     * Updates a supplier address
     * @param id the ID of supplier address to update
     * @param supplierAddress a SupplierAddress entity containing
     *                        streetAddress, postalCode, city and country
     * @return updated SupplierAddress entity
     */
    @PutMapping("/{id}")
    public SupplierAddress updateSupplierAddress(
            @PathVariable Integer id,
            @RequestBody SupplierAddress supplierAddress) {

        return supplierAddressService.updateSupplierAddress(id, supplierAddress);
    }

    /**
     * Removes a supplier address
     * @param id the ID of supplier address to remove
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeSupplierAddress(@PathVariable Integer id) {
        supplierAddressService.removeSupplierAddress(id);
        return ResponseEntity.noContent().build();
    }
}
