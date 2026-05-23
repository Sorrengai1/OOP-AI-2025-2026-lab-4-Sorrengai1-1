package ua.opnu.labwork3.repository;

import ua.opnu.labwork3.entity.Coworking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CoworkingRepository extends JpaRepository<Coworking, Long> {
    List<Coworking> findByNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrAddressContainingIgnoreCase(
            String name, String city, String address);
}