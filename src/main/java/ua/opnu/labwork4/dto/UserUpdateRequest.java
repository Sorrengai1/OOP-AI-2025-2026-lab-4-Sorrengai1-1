package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO для оновлення даних користувача")
public class UserUpdateRequest {

    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50)
    @Pattern(regexp = ".*\\S.*")
    @Schema(description = "Ім'я користувача", example = "Анна", requiredMode = Schema.RequiredMode.REQUIRED)
    private String firstName;

    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50)
    @Pattern(regexp = ".*\\S.*")
    @Schema(description = "Прізвище користувача", example = "Задорожна", requiredMode = Schema.RequiredMode.REQUIRED)
    private String lastName;

    @NotBlank(message = "Email не може бути порожнім")
    @Email
    @Size(max = 100)
    @Schema(description = "Електронна пошта (унікальна)", example = "annazadorozhnay@gmail.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @NotBlank(message = "Телефон не може бути порожнім")
    @Size(min = 10, max = 20)
    @Pattern(regexp = "^[\\+0-9\\s]+$")
    @Schema(description = "Номер телефону", example = "+380981010810", requiredMode = Schema.RequiredMode.REQUIRED)
    private String phone;

    public UserUpdateRequest() {}

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}