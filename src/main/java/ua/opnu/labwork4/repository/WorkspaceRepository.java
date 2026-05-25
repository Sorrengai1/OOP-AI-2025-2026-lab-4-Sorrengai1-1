package ua.opnu.labwork4.repository;

import ua.opnu.labwork4.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    List<Workspace> findByCoworkingId(Long coworkingId);
    List<Workspace> findByNameContainingIgnoreCase(String name);
}