package ua.opnu.labwork4.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork4.dto.*;
import ua.opnu.labwork4.service.WorkspaceService;

import java.util.List;

@Tag(name = "Робочі місця", description = "Управління робочими місцями в коворкінгах: створення, оновлення, видалення, перегляд за коворкінгом")
@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @Operation(summary = "Створити робоче місце",
            description = "Створює нове робоче місце. Назва обов'язкова (2-150 символів), місткість має бути додатним числом, статус обов'язковий (AVAILABLE, OCCUPIED, MAINTENANCE).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Робоче місце створено",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<WorkspaceResponse> create(@Valid @RequestBody WorkspaceCreateRequest request) {
        return ResponseEntity.ok(workspaceService.createWorkspace(request));
    }

    @Operation(summary = "Отримати всі робочі місця",
            description = "Повертає список усіх робочих місць у системі")
    @ApiResponse(responseCode = "200", description = "Список робочих місць (може бути порожнім)",
            content = @Content(schema = @Schema(implementation = WorkspaceResponse.class)))
    @GetMapping
    public ResponseEntity<List<WorkspaceResponse>> getAll() {
        return ResponseEntity.ok(workspaceService.getAllWorkspaces());
    }

    @Operation(summary = "Отримати робоче місце за ID",
            description = "Повертає детальну інформацію про конкретне робоче місце")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Робоче місце знайдено",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponse.class))),
            @ApiResponse(responseCode = "404", description = "Робоче місце з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceResponse> get(@Parameter(description = "ID робочого місця") @PathVariable Long id) {
        return ResponseEntity.ok(workspaceService.getWorkspaceById(id));
    }

    @Operation(summary = "Оновити робоче місце",
            description = "Оновлює дані робочого місця. Можна змінити назву, місткість або статус.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані оновлено",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Робоче місце не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<WorkspaceResponse> update(@PathVariable Long id, @Valid @RequestBody WorkspaceUpdateRequest request) {
        return ResponseEntity.ok(workspaceService.updateWorkspace(id, request));
    }

    @Operation(summary = "Видалити робоче місце",
            description = "Видаляє робоче місце. Якщо на це робоче місце є активні бронювання, видалення неможливе.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Робоче місце видалено"),
            @ApiResponse(responseCode = "404", description = "Робоче місце не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Неможливо видалити: є активні бронювання",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workspaceService.deleteWorkspace(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Отримати робочі місця за коворкінгом",
            description = "Повертає список усіх робочих місць, які належать вказаному коворкінгу")
    @ApiResponse(responseCode = "200", description = "Список робочих місць",
            content = @Content(schema = @Schema(implementation = WorkspaceResponse.class)))
    @GetMapping("/coworking/{coworkingId}")
    public ResponseEntity<List<WorkspaceResponse>> getByCoworking(@Parameter(description = "ID коворкінгу") @PathVariable Long coworkingId) {
        return ResponseEntity.ok(workspaceService.getWorkspacesByCoworking(coworkingId));
    }
}