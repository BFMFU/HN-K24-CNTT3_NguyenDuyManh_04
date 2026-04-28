package ra.app.product.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.app.product.model.entity.Spacecraft;

@Repository
public interface SpacecraftRepository extends JpaRepository<Spacecraft,Long> {
	Page<Spacecraft> findByNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(String name, String manufacturer, Pageable pageable);
}
