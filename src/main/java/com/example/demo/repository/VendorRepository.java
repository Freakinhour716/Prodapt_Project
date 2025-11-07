package com.example.demo.repository;

import com.example.demo.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Integer> {
    // You can define custom queries here if needed, e.g., to find a vendor by name
    Vendor findByVendorName(String vendorName);
}
