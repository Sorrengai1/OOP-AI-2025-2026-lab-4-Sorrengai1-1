package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO для створення нового користувача")
public class UserCreateRequest {

    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50, message = "Ім'я має містити від 2 до 50 символів")
    @Pattern(regexp = ".*\\S.*", message = "Ім'я не може складатися лише з пробілів")
    @Schema(description = "Ім'я користувача", example = "Анна", requiredMode = Schema.RequiredMode.REQUIRED)
    private String firstName;

    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50, message = "Прізвище має містити від 2 до 50 символів")
    @Pattern(regexp = ".*\\S.*", message = "Прізвище не може складатися лише з пробілів")
    @Schema(description = "Прізвище користувача", example = "Задорожна", requiredMode = Schema.RequiredMode.REQUIRED)
    private String lastName;

    @NotBlank(message = "Email не може бути порожнім")
    @Email(message = "Некоректний формат email")
    @Size(max = 100, message = "Email не може перевищувати 100 символів")
    @Schema(description = "Електронна пошта (унікальна)", example = "annazadorozhnay@gmail.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank(message = "Телефон не може бути порожнім")
    @Size(min = 10, max = 20, message = "Телефон має містити від 10 до 20 символів")
    @Pattern(regexp = "^[\\+0-9\\s]+$", message = "Телефон може містити лише цифри, пробіли та символ +")
    @Schema(description = "Номер телефону", example = "+380981010810", requiredMode = Schema.RequiredMode.REQUIRED)
    private String phone;

    public UserCreateRequest() {}

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}