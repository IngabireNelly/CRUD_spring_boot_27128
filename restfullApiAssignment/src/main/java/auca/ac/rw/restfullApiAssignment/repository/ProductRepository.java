package auca.ac.rw.restfullApiAssignment.repository;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}