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
import ua.opnu.labwork4.service.WorkspaceTypeService;

import java.util.List;

@Tag(name = "Типи робочих місць", description = "Управління типами робочих місць (open space, private office, meeting room): створення, оновлення, видалення, прив'язка до робочих місць")
@RestController
@RequestMapping("/workspace-types")
public class WorkspaceTypeController {

    private final WorkspaceTypeService workspaceTypeService;

    public WorkspaceTypeController(WorkspaceTypeService workspaceTypeService) {
        this.workspaceTypeService = workspaceTypeService;
    }

    @Operation(summary = "Створити тип робочого місця",
            description = "Створює новий тип (наприклад, Open Space, Private Office, Meeting Room). Назва обов'язкова (2-150 символів), опис обов'язковий (10-2000 символів).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип створено",
                    content = @Content(schema = @Schema(implementation = WorkspaceTypeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<WorkspaceTypeResponse> create(@Valid @RequestBody WorkspaceTypeCreateRequest request) {
        return ResponseEntity.ok(workspaceTypeService.createType(request));
    }

    @Operation(summary = "Отримати всі типи",
            description = "Повертає список усіх типів робочих місць у системі")
    @ApiResponse(responseCode = "200", description = "Список типів (може бути порожнім)",
            content = @Content(schema = @Schema(implementation = WorkspaceTypeResponse.class)))
    @GetMapping
    public ResponseEntity<List<WorkspaceTypeResponse>> getAll() {
        return ResponseEntity.ok(workspaceTypeService.getAllTypes());
    }

    @Operation(summary = "Отримати тип за ID",
            description = "Повертає детальну інформацію про конкретний тип робочого місця")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип знайдено",
                    content = @Content(schema = @Schema(implementation = WorkspaceTypeResponse.class))),
            @ApiResponse(responseCode = "404", description = "Тип з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceTypeResponse> get(@Parameter(description = "ID типу") @PathVariable Long id) {
        return ResponseEntity.ok(workspaceTypeService.getTypeById(id));
    }

    @Operation(summary = "Оновити тип",
            description = "Оновлює назву або опис типу робочого місця")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані оновлено",
                    content = @Content(schema = @Schema(implementation = WorkspaceTypeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Тип не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<WorkspaceTypeResponse> update(@PathVariable Long id, @Valid @RequestBody WorkspaceTypeUpdateRequest request) {
        return ResponseEntity.ok(workspaceTypeService.updateType(id, request));
    }

    @Operation(summary = "Видалити тип",
            description = "Видаляє тип робочого місця. Якщо тип використовується в робочих місцях, видалення неможливе.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Тип видалено"),
            @ApiResponse(responseCode = "404", description = "Тип не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Неможливо видалити: тип використовується в робочих місцях",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workspaceTypeService.deleteType(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Додати тип до робочого місця",
            description = "Прив'язує існуючий тип до робочого місця (зв'язок багато-до-багатьох).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип додано до робочого місця"),
            @ApiResponse(responseCode = "404", description = "Робоче місце або тип не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> addTypeToWorkspace(@Parameter(description = "ID робочого місця") @PathVariable Long workspaceId,
                                                   @Parameter(description = "ID типу") @PathVariable Long typeId) {
        workspaceTypeService.addTypeToWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Видалити тип з робочого місця",
            description = "Відв'язує тип від робочого місця.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Тип видалено з робочого місця"),
            @ApiResponse(responseCode = "404", description = "Робоче місце або тип не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/workspaces/{workspaceId}/types/{typeId}")
    public ResponseEntity<Void> removeTypeFromWorkspace(@Parameter(description = "ID робочого місця") @PathVariable Long workspaceId,
                                                        @Parameter(description = "ID типу") @PathVariable Long typeId) {
        workspaceTypeService.removeTypeFromWorkspace(workspaceId, typeId);
        return ResponseEntity.ok().build();
    }
}