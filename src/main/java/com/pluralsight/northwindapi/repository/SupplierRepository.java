package com.pluralsight.northwindapi.repository;

import com.pluralsight.northwindapi.model.Suppliers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Suppliers, Integer> {
}
