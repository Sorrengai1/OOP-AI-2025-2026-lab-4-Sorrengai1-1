package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.*;
import ua.opnu.labwork4.entity.WorkspaceType;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.WorkspaceRepository;
import ua.opnu.labwork4.repository.WorkspaceTypeRepository;
import ua.opnu.labwork4.exception.ConflictOperationException;
import java.util.Map;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkspaceTypeService {

    private final WorkspaceTypeRepository workspaceTypeRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceTypeService(WorkspaceTypeRepository workspaceTypeRepository, WorkspaceRepository workspaceRepository) {
        this.workspaceTypeRepository = workspaceTypeRepository;
        this.workspaceRepository = workspaceRepository;
    }

    private WorkspaceTypeResponse toResponse(WorkspaceType type) {
        WorkspaceTypeResponse response = new WorkspaceTypeResponse();
        response.setId(type.getId());
        response.setName(type.getName());
        response.setDescription(type.getDescription());
        return response;
    }

    private WorkspaceType toEntity(WorkspaceTypeCreateRequest request) {
        WorkspaceType type = new WorkspaceType();
        type.setName(request.getName());
        type.setDescription(request.getDescription());
        return type;
    }

    private void updateEntity(WorkspaceType type, WorkspaceTypeUpdateRequest request) {
        type.setName(request.getName());
        type.setDescription(request.getDescription());
    }

    public WorkspaceTypeResponse createType(WorkspaceTypeCreateRequest request) {
        WorkspaceType type = toEntity(request);
        return toResponse(workspaceTypeRepository.save(type));
    }

    public List<WorkspaceTypeResponse> getAllTypes() {
        return workspaceTypeRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public WorkspaceTypeResponse getTypeById(Long id) {
        WorkspaceType type = workspaceTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тип з id " + id + " не знайдено"));
        return toResponse(type);
    }

    public WorkspaceTypeResponse updateType(Long id, WorkspaceTypeUpdateRequest request) {
        WorkspaceType type = workspaceTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тип з id " + id + " не знайдено"));
        updateEntity(type, request);
        return toResponse(workspaceTypeRepository.save(type));
    }

    // Бізнес-правило 4: не можна видалити тип, який використовується в робочих місцях
    public void deleteType(Long id) {
        WorkspaceType type = workspaceTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тип з id " + id + " не знайдено"));
        if (!type.getWorkspaces().isEmpty()) {
            throw new ConflictOperationException("Неможливо видалити тип: він використовується в робочих місцях");
        }
        workspaceTypeRepository.deleteById(id);
    }

    // Бізнес-правило 2: перевірка існування сутностей перед додаванням зв'язку
    public void addTypeToWorkspace(Long workspaceId, Long typeId) {
        var workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + workspaceId + " не знайдено"));
        var type = workspaceTypeRepository.findById(typeId)
                .orElseThrow(() -> new ResourceNotFoundException("Тип з id " + typeId + " не знайдено"));
        if (!workspace.getTypes().contains(type)) {
            workspace.getTypes().add(type);
            workspaceRepository.save(workspace);
        }
    }

    public void removeTypeFromWorkspace(Long workspaceId, Long typeId) {
        var workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + workspaceId + " не знайдено"));
        workspace.getTypes().removeIf(t -> t.getId().equals(typeId));
        workspaceRepository.save(workspace);
    }

    // Аналітика
    public Map<String, Long> countWorkspacesByType() {
        return Map.of();
    }
}