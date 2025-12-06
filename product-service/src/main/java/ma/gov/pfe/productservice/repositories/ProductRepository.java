package ma.gov.pfe.productservice.repositories;

import ma.gov.pfe.productservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
