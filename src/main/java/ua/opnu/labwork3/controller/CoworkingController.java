package ua.opnu.labwork3.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork3.dto.*;
import ua.opnu.labwork3.service.CoworkingService;

import java.util.List;

@RestController
@RequestMapping("/coworkings")
public class CoworkingController {

    private final CoworkingService coworkingService;

    public CoworkingController(CoworkingService coworkingService) {
        this.coworkingService = coworkingService;
    }

    @PostMapping
    public ResponseEntity<CoworkingResponse> create(@Valid @RequestBody CoworkingCreateRequest request) {
        return ResponseEntity.ok(coworkingService.createCoworking(request));
    }

    @GetMapping
    public ResponseEntity<List<CoworkingResponse>> getAll() {
        return ResponseEntity.ok(coworkingService.getAllCoworkings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoworkingResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getCoworkingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoworkingResponse> update(@PathVariable Long id, @Valid @RequestBody CoworkingUpdateRequest request) {
        return ResponseEntity.ok(coworkingService.updateCoworking(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        coworkingService.deleteCoworking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/workspaces")
    public ResponseEntity<List<WorkspaceResponse>> getWorkspaces(@PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getWorkspacesByCoworkingId(id));
    }
}