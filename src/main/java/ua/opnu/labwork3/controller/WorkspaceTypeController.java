package ua.opnu.labwork3.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork3.dto.*;
import ua.opnu.labwork3.service.WorkspaceTypeService;

import java.util.List;

@RestController
@RequestMapping("/workspace-types")
public class WorkspaceTypeController {

    private final WorkspaceTypeService workspaceTypeService;

    public WorkspaceTypeController(WorkspaceTypeService workspaceTypeService) {
        this.workspaceTypeService = workspaceTypeService;
    }

    @PostMapping
    public ResponseEntity<WorkspaceTypeResponse> create(@Valid @RequestBody WorkspaceTypeCreateRequest request) {
        return ResponseEntity.ok(workspaceTypeService.createType(request));
    }

    @GetMapping
    public ResponseEntity<List<WorkspaceTypeResponse>> getAll() {
        return ResponseEntity.ok(workspaceTypeService.getAllTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceTypeResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(workspaceTypeService.getTypeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkspaceTypeResponse> update(@PathVariable Long id, @Valid @RequestBody WorkspaceTypeUpdateRequest request) {
        return ResponseEntity.ok(workspaceTypeService.updateType(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workspaceTypeService.deleteType(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> addTypeToWorkspace(@PathVariable Long workspaceId, @PathVariable Long typeId) {
        workspaceTypeService.addTypeToWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> removeTypeFromWorkspace(@PathVariable Long workspaceId, @PathVariable Long typeId) {
        workspaceTypeService.removeTypeFromWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }
}