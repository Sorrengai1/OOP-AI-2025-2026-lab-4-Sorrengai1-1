package ua.opnu.labwork3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork3.entity.Coworking;
import ua.opnu.labwork3.entity.User;
import ua.opnu.labwork3.entity.Workspace;
import ua.opnu.labwork3.service.CoworkingService;
import ua.opnu.labwork3.service.UserService;
import ua.opnu.labwork3.service.WorkspaceService;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final WorkspaceService workspaceService;
    private final UserService userService;
    private final CoworkingService coworkingService;

    public SearchController(WorkspaceService workspaceService,
                            UserService userService,
                            CoworkingService coworkingService) {
        this.workspaceService = workspaceService;
        this.userService = userService;
        this.coworkingService = coworkingService;
    }

    @GetMapping("/workspaces")
    public ResponseEntity<List<Workspace>> searchWorkspaces(@RequestParam String query) {
        return ResponseEntity.ok(workspaceService.searchWorkspaces(query));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> searchUsers(@RequestParam String query) {
        return ResponseEntity.ok(userService.searchUsers(query));
    }

    @GetMapping("/coworkings")
    public ResponseEntity<List<Coworking>> searchCoworkings(@RequestParam String query) {
        return ResponseEntity.ok(coworkingService.searchCoworkings(query));
    }
}