package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.*;
import ua.opnu.labwork4.entity.Coworking;
import ua.opnu.labwork4.entity.Workspace;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.CoworkingRepository;
import ua.opnu.labwork4.repository.WorkspaceRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoworkingService {

    private final CoworkingRepository coworkingRepository;
    private final WorkspaceRepository workspaceRepository;

    public CoworkingService(CoworkingRepository coworkingRepository, WorkspaceRepository workspaceRepository) {
        this.coworkingRepository = coworkingRepository;
        this.workspaceRepository = workspaceRepository;
    }

    private CoworkingResponse toResponse(Coworking coworking) {
        CoworkingResponse response = new CoworkingResponse();
        response.setId(coworking.getId());
        response.setName(coworking.getName());
        response.setCity(coworking.getCity());
        response.setAddress(coworking.getAddress());
        return response;
    }

    private Coworking toEntity(CoworkingCreateRequest request) {
        Coworking coworking = new Coworking();
        coworking.setName(request.getName());
        coworking.setCity(request.getCity());
        coworking.setAddress(request.getAddress());
        return coworking;
    }

    private void updateEntity(Coworking coworking, CoworkingUpdateRequest request) {
        coworking.setName(request.getName());
        coworking.setCity(request.getCity());
        coworking.setAddress(request.getAddress());
    }

    public CoworkingResponse createCoworking(CoworkingCreateRequest request) {
        Coworking coworking = toEntity(request);
        return toResponse(coworkingRepository.save(coworking));
    }

    public List<CoworkingResponse> getAllCoworkings() {
        return coworkingRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public CoworkingResponse getCoworkingById(Long id) {
        Coworking coworking = coworkingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Коворкінг з id " + id + " не знайдено"));
        return toResponse(coworking);
    }

    public CoworkingResponse updateCoworking(Long id, CoworkingUpdateRequest request) {
        Coworking coworking = coworkingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Коворкінг з id " + id + " не знайдено"));
        updateEntity(coworking, request);
        return toResponse(coworkingRepository.save(coworking));
    }

    // Бізнес-правило 4: не можна видалити коворкінг, якщо є робочі місця (активні)
    public void deleteCoworking(Long id) {
        Coworking coworking = coworkingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Коворкінг з id " + id + " не знайдено"));
        if (!coworking.getWorkspaces().isEmpty()) {
            throw new ConflictOperationException("Неможливо видалити коворкінг: в ньому є робочі місця");
        }
        coworkingRepository.deleteById(id);
    }

    public List<WorkspaceResponse> getWorkspacesByCoworkingId(Long coworkingId) {
        // Бізнес-правило 2: перевіряємо, чи існує коворкінг
        if (!coworkingRepository.existsById(coworkingId)) {
            throw new ResourceNotFoundException("Коворкінг з id " + coworkingId + " не знайдено");
        }
        List<Workspace> workspaces = workspaceRepository.findByCoworkingId(coworkingId);
        return workspaces.stream()
                .map(this::toWorkspaceResponse)
                .collect(Collectors.toList());
    }

    private WorkspaceResponse toWorkspaceResponse(Workspace workspace) {
        WorkspaceResponse response = new WorkspaceResponse();
        response.setId(workspace.getId());
        response.setName(workspace.getName());
        response.setCapacity(workspace.getCapacity());
        response.setStatus(workspace.getStatus());
        return response;
    }

    public List<CoworkingResponse> searchCoworkings(String query) {
        return coworkingRepository.findByNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrAddressContainingIgnoreCase(query, query, query)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }
}