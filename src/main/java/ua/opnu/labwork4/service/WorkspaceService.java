package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.*;
import ua.opnu.labwork4.entity.Workspace;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.repository.BookingRepository;
import ua.opnu.labwork4.repository.WorkspaceRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final BookingRepository bookingRepository;

    public WorkspaceService(WorkspaceRepository workspaceRepository, BookingRepository bookingRepository) {
        this.workspaceRepository = workspaceRepository;
        this.bookingRepository = bookingRepository;
    }

    private WorkspaceResponse toResponse(Workspace workspace) {
        WorkspaceResponse response = new WorkspaceResponse();
        response.setId(workspace.getId());
        response.setName(workspace.getName());
        response.setCapacity(workspace.getCapacity());
        response.setStatus(workspace.getStatus());
        return response;
    }

    private Workspace toEntity(WorkspaceCreateRequest request) {
        Workspace workspace = new Workspace();
        workspace.setName(request.getName());
        workspace.setCapacity(request.getCapacity());
        workspace.setStatus(request.getStatus());
        return workspace;
    }

    private void updateEntity(Workspace workspace, WorkspaceUpdateRequest request) {
        workspace.setName(request.getName());
        workspace.setCapacity(request.getCapacity());
        workspace.setStatus(request.getStatus());
    }

    public WorkspaceResponse createWorkspace(WorkspaceCreateRequest request) {
        Workspace workspace = toEntity(request);
        return toResponse(workspaceRepository.save(workspace));
    }

    public List<WorkspaceResponse> getAllWorkspaces() {
        return workspaceRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public WorkspaceResponse getWorkspaceById(Long id) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + id + " не знайдено"));
        return toResponse(workspace);
    }

    public WorkspaceResponse updateWorkspace(Long id, WorkspaceUpdateRequest request) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + id + " не знайдено"));
        updateEntity(workspace, request);
        return toResponse(workspaceRepository.save(workspace));
    }

    public void deleteWorkspace(Long id) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + id + " не знайдено"));
        boolean hasActiveBookings = bookingRepository.findByWorkspaceId(id).stream()
                .anyMatch(b -> b.getStatus() == ua.opnu.labwork4.entity.BookingStatus.ACTIVE);
        if (hasActiveBookings) {
            throw new ConflictOperationException("Неможливо видалити робоче місце: є активні бронювання");
        }
        workspaceRepository.deleteById(id);
    }

    public List<WorkspaceResponse> getWorkspacesByCoworking(Long coworkingId) {
        return workspaceRepository.findByCoworkingId(coworkingId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<WorkspaceResponse> searchWorkspaces(String query) {
        return workspaceRepository.findByNameContainingIgnoreCase(query)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    // Новий метод для AnalyticsController
    public long getCount() {
        return workspaceRepository.count();
    }
}