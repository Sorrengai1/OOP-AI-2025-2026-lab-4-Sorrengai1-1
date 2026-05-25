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
import ua.opnu.labwork4.service.CoworkingService;

import java.util.List;

@Tag(name = "Коворкінги", description = "Управління коворкінг-просторами: створення, оновлення, видалення, перегляд робочих місць у коворкінгу")
@RestController
@RequestMapping("/coworkings")
public class CoworkingController {

    private final CoworkingService coworkingService;

    public CoworkingController(CoworkingService coworkingService) {
        this.coworkingService = coworkingService;
    }

    @Operation(summary = "Створити коворкінг",
            description = "Створює новий коворкінг-простір. Поля name, city, address обов'язкові.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Коворкінг успішно створений",
                    content = @Content(schema = @Schema(implementation = CoworkingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації (некоректні дані)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<CoworkingResponse> create(@Valid @RequestBody CoworkingCreateRequest request) {
        return ResponseEntity.ok(coworkingService.createCoworking(request));
    }

    @Operation(summary = "Отримати всі коворкінги",
            description = "Повертає список усіх коворкінг-просторів у системі")
    @ApiResponse(responseCode = "200", description = "Список коворкінгів (може бути порожнім)",
            content = @Content(schema = @Schema(implementation = CoworkingResponse.class)))
    @GetMapping
    public ResponseEntity<List<CoworkingResponse>> getAll() {
        return ResponseEntity.ok(coworkingService.getAllCoworkings());
    }

    @Operation(summary = "Отримати коворкінг за ID",
            description = "Повертає детальну інформацію про конкретний коворкінг-простір")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Коворкінг знайдений",
                    content = @Content(schema = @Schema(implementation = CoworkingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Коворкінг з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<CoworkingResponse> get(@Parameter(description = "ID коворкінгу") @PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getCoworkingById(id));
    }

    @Operation(summary = "Оновити коворкінг",
            description = "Оновлює дані коворкінгу. Можна змінити назву, місто або адресу.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані оновлено",
                    content = @Content(schema = @Schema(implementation = CoworkingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Коворкінг не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<CoworkingResponse> update(@PathVariable Long id, @Valid @RequestBody CoworkingUpdateRequest request) {
        return ResponseEntity.ok(coworkingService.updateCoworking(id, request));
    }

    @Operation(summary = "Видалити коворкінг",
            description = "Видаляє коворкінг-простір. Якщо коворкінг має робочі місця, видалення неможливе.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Коворкінг видалений"),
            @ApiResponse(responseCode = "404", description = "Коворкінг не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Неможливо видалити: коворкінг містить робочі місця",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        coworkingService.deleteCoworking(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Отримати робочі місця коворкінгу",
            description = "Повертає список усіх робочих місць, які знаходяться у вказаному коворкінгу")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список робочих місць",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponse.class))),
            @ApiResponse(responseCode = "404", description = "Коворкінг не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}/workspaces")
    public ResponseEntity<List<WorkspaceResponse>> getWorkspaces(@PathVariable Long id) {
        return ResponseEntity.ok(coworkingService.getWorkspacesByCoworkingId(id));
    }
}