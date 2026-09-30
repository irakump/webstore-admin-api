package com.webstore.customers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService service) {
        this.customerService = service;
    }

    /**
     * Gets all customers
     * @return a list of customers
     */
    @GetMapping("")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    /**
     * Gets one customer
     * @param id the ID of customer to get
     * @return a HTTP response containing the desired customer
     */
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Integer id) {
        Customer existingCustomer = customerService.getCustomerById(id);
        return ResponseEntity.ok(existingCustomer);
    }

    /**
     * Creates a customer
     * @param customer a customer entity to create
     * @return an HTTP response containing the new customer
     */
    @PostMapping("")
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer) {
        Customer createdCustomer = customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
    }

    /**
     *
     * @param id the ID of a customer to update
     * @param customer the customer entity with values firstName, lastName, email and phone
     * @return an updated customer
     */
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Integer id, @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    /**
     * Removes a customer
     * @param id the ID of a customer to remove
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeCustomer(@PathVariable Integer id) {
        customerService.removeCustomer(id);
        return ResponseEntity.noContent().build();
    }

}
