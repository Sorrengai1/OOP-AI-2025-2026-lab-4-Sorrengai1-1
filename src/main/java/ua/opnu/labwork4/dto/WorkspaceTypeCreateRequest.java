package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO для створення нового типу робочого місця")
public class WorkspaceTypeCreateRequest {

    @NotBlank(message = "Назва типу обов'язкова")
    @Size(min = 2, max = 150, message = "Назва типу має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    @Schema(description = "Назва типу", example = "Open Space", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank(message = "Опис обов'язковий")
    @Size(min = 10, max = 2000, message = "Опис має містити від 10 до 2000 символів")
    @Schema(description = "Опис типу", example = "Велика кімната з вільним плануванням для командної роботи", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    public WorkspaceTypeCreateRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}