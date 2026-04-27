package ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.opnu.labwork2.entity.Workspace;
import ua.opnu.labwork2.repository.WorkspaceRepository;
import java.util.List;

@Service
@Transactional
public class WorkspaceService {
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceService(WorkspaceRepository workspaceRepository) {
        this.workspaceRepository = workspaceRepository;
    }

    public List<Workspace> getAllWorkspaces() {
        return workspaceRepository.findAll();
    }

    public Workspace getWorkspaceById(Long id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found with id: " + id));
    }

    public Workspace createWorkspace(Workspace workspace) {
        return workspaceRepository.save(workspace);
    }

    public Workspace updateWorkspace(Long id, Workspace details) {
        Workspace workspace = getWorkspaceById(id);
        workspace.setName(details.getName());
        workspace.setCapacity(details.getCapacity());
        workspace.setStatus(details.getStatus());
        // Оновлення зв'язку з коворкінгом, якщо потрібно
        if (details.getCoworking() != null) {
            workspace.setCoworking(details.getCoworking());
        }
        return workspaceRepository.save(workspace);
    }

    public void deleteWorkspace(Long id) {
        workspaceRepository.deleteById(id);
    }

    public List<Workspace> getWorkspacesByCoworking(Long coworkingId) {
        return workspaceRepository.findByCoworkingId(coworkingId);
    }

    public List<Workspace> searchWorkspaces(String query) {
        return workspaceRepository.findByNameContainingIgnoreCase(query);
    }

    public long getCount() {
        return workspaceRepository.count();
    }
}