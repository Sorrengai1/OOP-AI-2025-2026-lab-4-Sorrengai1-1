package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import ua.opnu.labwork4.entity.WorkspaceStatus;

@Schema(description = "DTO для створення нового робочого місця")
public class WorkspaceCreateRequest {

    @NotBlank(message = "Назва не може бути порожньою")
    @Size(min = 2, max = 150, message = "Назва має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    @Schema(description = "Назва робочого місця", example = "Open Space 1", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotNull(message = "Місткість обов'язкова")
    @Positive(message = "Місткість має бути додатним числом")
    @Schema(description = "Місткість робочого місця (кількість осіб)", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer capacity;

    @NotNull(message = "Статус обов'язковий")
    @Schema(description = "Статус робочого місця", allowableValues = {"AVAILABLE", "OCCUPIED", "MAINTENANCE"}, example = "AVAILABLE", requiredMode = Schema.RequiredMode.REQUIRED)
    private WorkspaceStatus status;

    public WorkspaceCreateRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }
}