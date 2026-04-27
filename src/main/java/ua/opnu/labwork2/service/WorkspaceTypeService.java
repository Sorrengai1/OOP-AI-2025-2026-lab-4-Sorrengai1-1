package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.opnu.labwork2.entity.Workspace;
import ua.opnu.labwork2.entity.WorkspaceType;
import ua.opnu.labwork2.repository.WorkspaceRepository;
import ua.opnu.labwork2.repository.WorkspaceTypeRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class WorkspaceTypeService {
    private final WorkspaceTypeRepository workspaceTypeRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceTypeService(WorkspaceTypeRepository workspaceTypeRepository,
                                WorkspaceRepository workspaceRepository) {
        this.workspaceTypeRepository = workspaceTypeRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public List<WorkspaceType> getAllTypes() {
        return workspaceTypeRepository.findAll();
    }

    public WorkspaceType getTypeById(Long id) {
        return workspaceTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkspaceType not found with id: " + id));
    }

    public WorkspaceType createType(WorkspaceType type) {
        return workspaceTypeRepository.save(type);
    }

    public void deleteType(Long id) {
        workspaceTypeRepository.deleteById(id);
    }

    public void addTypeToWorkspace(Long workspaceId, Long typeId) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new RuntimeException("Workspace not found with id: " + workspaceId));
        WorkspaceType type = getTypeById(typeId);
        workspace.getTypes().add(type);
        workspaceRepository.save(workspace);
    }

    public void removeTypeFromWorkspace(Long workspaceId, Long typeId) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new RuntimeException("Workspace not found with id: " + workspaceId));
        workspace.getTypes().removeIf(t -> t.getId().equals(typeId));
        workspaceRepository.save(workspace);
    }

    public Map<String, Long> countWorkspacesByType() {
        List<Object[]> results = workspaceTypeRepository.countWorkspacesByType();
        Map<String, Long> resultMap = new HashMap<>();
        for (Object[] row : results) {
            resultMap.put((String) row[0], (Long) row[1]);
        }
        return resultMap;
    }
}