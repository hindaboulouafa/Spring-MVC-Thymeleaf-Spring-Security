package net.hind.bdccensetspring.repository;

import net.hind.bdccensetspring.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}
