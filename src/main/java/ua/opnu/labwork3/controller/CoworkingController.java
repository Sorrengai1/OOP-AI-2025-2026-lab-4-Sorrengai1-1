package ua.opnu.labwork3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork3.entity.Coworking;
import ua.opnu.labwork3.entity.Workspace;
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
    public ResponseEntity<Coworking> createCoworking(@RequestBody Coworking coworking) {
        return ResponseEntity.ok(coworkingService.createCoworking(coworking));
    }

    @GetMapping
    public ResponseEntity<List<Coworking>> getAllCoworkings() {
        return ResponseEntity.ok(coworkingService.getAllCoworkings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coworking> getCoworkingById(@PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getCoworkingById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coworking> updateCoworking(@PathVariable Long id, @RequestBody Coworking coworking) {
        return ResponseEntity.ok(coworkingService.updateCoworking(id, coworking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCoworking(@PathVariable Long id) {
        coworkingService.deleteCoworking(id);
        return ResponseEntity.ok("Coworking deleted");
    }

    @GetMapping("/{id}/workspaces")
    public ResponseEntity<List<Workspace>> getWorkspacesByCoworking(@PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getWorkspacesByCoworkingId(id));
    }
}