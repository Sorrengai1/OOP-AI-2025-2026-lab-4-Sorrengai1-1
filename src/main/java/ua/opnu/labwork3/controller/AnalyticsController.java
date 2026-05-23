package ua.opnu.labwork3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.opnu.labwork3.service.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final WorkspaceService workspaceService;
    private final UserService userService;
    private final BookingService bookingService;
    private final WorkspaceTypeService workspaceTypeService;

    public AnalyticsController(WorkspaceService workspaceService,
                               UserService userService,
                               BookingService bookingService,
                               WorkspaceTypeService workspaceTypeService) {
        this.workspaceService = workspaceService;
        this.userService = userService;
        this.bookingService = bookingService;
        this.workspaceTypeService = workspaceTypeService;
    }

    @GetMapping("/workspaces/count")
    public ResponseEntity<Long> getWorkspacesCount() {
        return ResponseEntity.ok(workspaceService.getCount());
    }

    @GetMapping("/users/count")
    public ResponseEntity<Long> getUsersCount() {
        return ResponseEntity.ok(userService.getCount());
    }

    @GetMapping("/bookings/active")
    public ResponseEntity<Long> getActiveBookingsCount() {
        return ResponseEntity.ok(bookingService.getActiveBookingsCount());
    }

    @GetMapping("/workspaces/by-type")
    public ResponseEntity<Map<String, Long>> getWorkspacesByType() {
        return ResponseEntity.ok(workspaceTypeService.countWorkspacesByType());
    }

    @GetMapping("/coworkings/workload")
    public ResponseEntity<Map<Long, Long>> getCoworkingWorkload() {
        return ResponseEntity.ok(bookingService.getBookingsPerCoworking());
    }
}