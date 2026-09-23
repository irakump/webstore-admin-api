package com.webstore.suppliers;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository repository) {
        this.supplierRepository = repository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Integer id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
    }

    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public Supplier updateSupplier(Integer id, Supplier supplier) {
        Supplier existingSupplier = this.getSupplierById(id);

        existingSupplier.setName(supplier.getName());
        existingSupplier.setContactName(supplier.getContactName());
        existingSupplier.setPhone(supplier.getPhone());
        existingSupplier.setEmail(supplier.getEmail());

        return supplierRepository.save(existingSupplier);
    }

    public void removeSupplier(Integer id) {
        supplierRepository.deleteById(id);
    }
}
