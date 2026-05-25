package ua.opnu.labwork3.dto;

import jakarta.validation.constraints.*;

public class UserUpdateRequest {
    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50)
    @Pattern(regexp = ".*\\S.*")
    private String firstName;

    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50)
    @Pattern(regexp = ".*\\S.*")
    private String lastName;

    @NotBlank(message = "Email не може бути порожнім")
    @Email
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Телефон не може бути порожнім")
    @Size(min = 10, max = 20)
    @Pattern(regexp = "^[\\+0-9\\s]+$")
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