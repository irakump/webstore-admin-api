package com.webstore.supplieraddresses;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierAddressService {

    private final SupplierAddressRepository supplierAddressRepository;

    public SupplierAddressService(SupplierAddressRepository repository) {
        this.supplierAddressRepository = repository;
    }

    public SupplierAddress getSupplierAddressById(Integer id) {
        return supplierAddressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SupplierAddress not found"));
    }

    public List<SupplierAddress> getSupplierAddressesBySupplierId(Integer supplierId) {
        return supplierAddressRepository.findBySupplierId(supplierId);
    }

    public SupplierAddress addSupplierAddress(SupplierAddress address) {
        return supplierAddressRepository.save(address);
    }

    public SupplierAddress updateSupplierAddress(Integer id, SupplierAddress supplierAddress) {
        SupplierAddress existingAddress = this.getSupplierAddressById(id);

        existingAddress.setStreetAddress(supplierAddress.getStreetAddress());
        existingAddress.setPostalCode(supplierAddress.getPostalCode());
        existingAddress.setCity(supplierAddress.getCity());
        existingAddress.setCountry(supplierAddress.getCountry());

        return supplierAddressRepository.save(existingAddress);
    }

    public void removeSupplierAddress(Integer id) {
        supplierAddressRepository.deleteById(id);
    }
}
