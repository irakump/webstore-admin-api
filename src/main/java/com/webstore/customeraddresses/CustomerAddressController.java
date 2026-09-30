package com.webstore.customeraddresses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customeraddresses")
public class CustomerAddressController {
    private final CustomerAddressService customerAddressService;

    public CustomerAddressController(CustomerAddressService service) {
        this.customerAddressService = service;
    }

    /**
     * Gets customerAddress by id
     * @param id the ID of customer to get
     * @return an HTTP response containing the new customer
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerAddress> getCustomerAddressById(@PathVariable Integer id) {
        CustomerAddress createdAddress = customerAddressService.getCustomerAddressById(id);
        return ResponseEntity.ok(createdAddress);
    }

    /**
     * Gets all customerAddresses of a customer
     * @param customerId the ID of customer to get addresses
     * @return a List of customerAddresses
     */
    @GetMapping("/customer/{customerId}")
    public List<CustomerAddress> getCustomerAddressesByCustomerId(@PathVariable Integer customerId) {
        return customerAddressService.getCustomerAddressesByCustomerId(customerId);
    }

    /**
     * Creates new customer
     * @param address the CustomerAddress entity with parameters customerId, streetAddress, postalCode, city and country
     * @return created CustomerAddress
     */
    @PostMapping("")
    public ResponseEntity<CustomerAddress> addCustomerAddress(@RequestBody CustomerAddress address) {
        CustomerAddress createdAddress = customerAddressService.addCustomerAddress(address);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAddress);
    }

    /**
     * Updates a customer
     * @param id the ID of a customer to update
     * @param customerAddress a CustomerAddress entity containing streetAddress, postalCode, city and country parameters
     * @return updated CustomerAddress entity
     */
    @PutMapping("/{id}")
    public CustomerAddress updateCustomerAddress(@PathVariable Integer id, @RequestBody CustomerAddress customerAddress) {
        return customerAddressService.updateCustomerAddress(id, customerAddress);
    }

    /**
     * Removes a customer
     * @param id the ID of a customer to remove
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCustomerAddress(@PathVariable Integer id) {
        customerAddressService.removeCustomerAddress(id);
        return ResponseEntity.noContent().build();
    }
}
