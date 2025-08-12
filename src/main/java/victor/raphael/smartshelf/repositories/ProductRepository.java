package victor.raphael.smartshelf.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import victor.raphael.smartshelf.models.ProductModel;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<ProductModel, UUID> {
}
