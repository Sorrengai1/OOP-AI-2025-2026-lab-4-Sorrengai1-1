package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO відповіді з даними користувача")
public class UserResponse {

    @Schema(description = "Унікальний ідентифікатор користувача", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Ім'я користувача", example = "Анна")
    private String firstName;

    @Schema(description = "Прізвище користувача", example = "Задорожна")
    private String lastName;

    @Schema(description = "Електронна пошта", example = "annazadorozhnay@gmail.com")
    private String email;

    @Schema(description = "Номер телефону", example = "+380981010810")
    private String phone;

    public UserResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}