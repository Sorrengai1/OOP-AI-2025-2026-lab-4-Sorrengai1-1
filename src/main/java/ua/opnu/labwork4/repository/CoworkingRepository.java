package ua.opnu.labwork4.repository;

import ua.opnu.labwork4.entity.Coworking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CoworkingRepository extends JpaRepository<Coworking, Long> {
    List<Coworking> findByNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrAddressContainingIgnoreCase(
            String name, String city, String address);
}