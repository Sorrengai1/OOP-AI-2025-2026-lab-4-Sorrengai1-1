package ua.opnu.labwork2.repository;

import ua.opnu.labwork2.entity.WorkspaceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface WorkspaceTypeRepository extends JpaRepository<WorkspaceType, Long> {
    @Query("SELECT wt.name, COUNT(w) FROM WorkspaceType wt LEFT JOIN wt.workspaces w GROUP BY wt.name")
    List<Object[]> countWorkspacesByType();
}