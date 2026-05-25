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
import ua.opnu.labwork4.service.UserService;
import ua.opnu.labwork4.service.BookingService;

import java.util.List;

@Tag(name = "Користувачі", description = "Управління користувачами системи: реєстрація, оновлення, пошук, видалення, перегляд бронювань")
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final BookingService bookingService;

    public UserController(UserService userService, BookingService bookingService) {
        this.userService = userService;
        this.bookingService = bookingService;
    }

    @Operation(summary = "Створити користувача",
            description = "Реєстрація нового користувача. Поля firstName, lastName, email, phone обов'язкові. Email має бути унікальним.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Користувач успішно створений",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації (некоректні дані)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Email вже використовується",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserCreateRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @Operation(summary = "Отримати всіх користувачів",
            description = "Повертає список усіх зареєстрованих користувачів")
    @ApiResponse(responseCode = "200", description = "Список користувачів (може бути порожнім)",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @Operation(summary = "Отримати користувача за ID",
            description = "Повертає детальну інформацію про конкретного користувача")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Користувач знайдений",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "404", description = "Користувача з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> get(@Parameter(description = "ID користувача") @PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @Operation(summary = "Оновити користувача",
            description = "Оновлює всі поля користувача. Email має бути унікальним.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані оновлено",
                    content = @Content(schema = @Schema(implementation = UserResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Email вже використовується іншим користувачем",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @Operation(summary = "Видалити користувача",
            description = "Видаляє користувача з системи. Якщо користувач має активні бронювання, видалення неможливе.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Користувач видалений"),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Неможливо видалити: користувач має активні бронювання",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Отримати бронювання користувача",
            description = "Повертає всі бронювання (активні, завершені, скасовані) для вказаного користувача")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список бронювань",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Користувача не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}/bookings")
    public ResponseEntity<List<BookingResponse>> getUserBookings(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingsByUser(id));
    }
}