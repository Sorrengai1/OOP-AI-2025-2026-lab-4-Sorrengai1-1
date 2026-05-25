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
import ua.opnu.labwork4.service.BookingService;

import java.util.List;

@Tag(name = "Бронювання", description = "Управління бронюваннями робочих місць: створення, зміна, скасування, перегляд активних бронювань")
@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Operation(summary = "Створити бронювання",
            description = "Створює нове бронювання для вказаного користувача та робочого місця. Час початку не може бути в минулому, час закінчення має бути після часу початку. Не можна створити бронювання, якщо на цей час робоче місце вже заброньоване.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання створено",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації (некоректний час або статус)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Користувача або робоче місце не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт часу: робоче місце вже заброньоване на цей період",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingCreateRequest request,
                                                  @RequestParam @Parameter(description = "ID користувача") Long userId,
                                                  @RequestParam @Parameter(description = "ID робочого місця") Long workspaceId) {
        return ResponseEntity.ok(bookingService.createBooking(request, userId, workspaceId));
    }

    @Operation(summary = "Отримати всі бронювання",
            description = "Повертає список усіх бронювань у системі (активні, завершені, скасовані)")
    @ApiResponse(responseCode = "200", description = "Список бронювань (може бути порожнім)",
            content = @Content(schema = @Schema(implementation = BookingResponse.class)))
    @GetMapping
    public ResponseEntity<List<BookingResponse>> getAll() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @Operation(summary = "Отримати бронювання за ID",
            description = "Повертає детальну інформацію про конкретне бронювання")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання знайдено",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Бронювання з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> get(@Parameter(description = "ID бронювання") @PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @Operation(summary = "Оновити бронювання",
            description = "Оновлює час або статус бронювання. Статус можна змінити на CANCELLED (скасовано) або FINISHED (завершено).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання оновлено",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Бронювання не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<BookingResponse> update(@PathVariable Long id, @Valid @RequestBody BookingUpdateRequest request) {
        return ResponseEntity.ok(bookingService.updateBooking(id, request));
    }

    @Operation(summary = "Скасувати бронювання",
            description = "Скасовує бронювання (змінює статус на CANCELLED). Бронювання не видаляється з бази даних, а лише позначається як скасоване.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Бронювання скасовано"),
            @ApiResponse(responseCode = "404", description = "Бронювання не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Отримати активні бронювання",
            description = "Повертає список усіх активних бронювань (зі статусом ACTIVE)")
    @ApiResponse(responseCode = "200", description = "Список активних бронювань",
            content = @Content(schema = @Schema(implementation = BookingResponse.class)))
    @GetMapping("/active")
    public ResponseEntity<List<BookingResponse>> getActive() {
        return ResponseEntity.ok(bookingService.getActiveBookings());
    }
}