package com.webstore.customeraddresses;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerAddressService {
    private final CustomerAddressRepository customerAddressRepository;

    public CustomerAddressService(CustomerAddressRepository repository) {
        this.customerAddressRepository = repository;
    }

    public CustomerAddress getCustomerAddressById(Integer id) {
        return customerAddressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CustomerAddress not found"));
    }

    public List<CustomerAddress> getCustomerAddressesByCustomerId(Integer customerId) {
        return customerAddressRepository.findByCustomerId(customerId);
    }

    public CustomerAddress addCustomerAddress(CustomerAddress address) {
        return customerAddressRepository.save(address);
    }

    public CustomerAddress updateCustomerAddress(Integer id, CustomerAddress customerAddress) {
        CustomerAddress existingAddress = this.getCustomerAddressById(id);
        existingAddress.setStreetAddress(customerAddress.getStreetAddress());
        existingAddress.setPostalCode(customerAddress.getPostalCode());
        existingAddress.setCity(customerAddress.getCity());
        existingAddress.setCountry(customerAddress.getCountry());

        return customerAddressRepository.save(existingAddress);
    }

    public void removeCustomerAddress(Integer id) {
        customerAddressRepository.deleteById(id);
    }
}
