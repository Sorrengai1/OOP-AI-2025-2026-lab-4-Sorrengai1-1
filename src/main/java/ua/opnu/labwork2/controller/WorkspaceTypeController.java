package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.entity.WorkspaceType;
import ua.opnu.labwork2.service.WorkspaceTypeService;

import java.util.List;

@RestController
@RequestMapping("/workspace-types")
public class WorkspaceTypeController {

    private final WorkspaceTypeService workspaceTypeService;

    public WorkspaceTypeController(WorkspaceTypeService workspaceTypeService) {
        this.workspaceTypeService = workspaceTypeService;
    }

    @PostMapping
    public ResponseEntity<WorkspaceType> createType(@RequestBody WorkspaceType type) {
        return ResponseEntity.ok(workspaceTypeService.createType(type));
    }

    @GetMapping
    public ResponseEntity<List<WorkspaceType>> getAllTypes() {
        return ResponseEntity.ok(workspaceTypeService.getAllTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceType> getTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(workspaceTypeService.getTypeById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteType(@PathVariable Long id) {
        workspaceTypeService.deleteType(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> addTypeToWorkspace(@PathVariable Long workspaceId,
                                                   @PathVariable Long typeId) {
        workspaceTypeService.addTypeToWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> removeTypeFromWorkspace(@PathVariable Long workspaceId,
                                                        @PathVariable Long typeId) {
        workspaceTypeService.removeTypeFromWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }
}