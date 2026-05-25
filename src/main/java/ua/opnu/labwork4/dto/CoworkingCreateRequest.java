package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO для створення нового коворкінгу")
public class CoworkingCreateRequest {

    @NotBlank(message = "Назва коворкінгу є обов'язковою")
    @Size(min = 2, max = 150, message = "Назва має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    @Schema(description = "Назва коворкінгу", example = "Creative Hub", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank(message = "Місто є обов'язковим")
    @Size(min = 2, max = 150, message = "Місто має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Місто не може складатися лише з пробілів")
    @Schema(description = "Місто розташування", example = "Київ", requiredMode = Schema.RequiredMode.REQUIRED)
    private String city;

    @NotBlank(message = "Адреса є обов'язковою")
    @Size(min = 5, max = 200, message = "Адреса має містити від 5 до 200 символів")
    @Pattern(regexp = ".*\\S.*", message = "Адреса не може складатися лише з пробілів")
    @Schema(description = "Адреса коворкінгу", example = "вул. Хрещатик, 22", requiredMode = Schema.RequiredMode.REQUIRED)
    private String address;

    public CoworkingCreateRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}