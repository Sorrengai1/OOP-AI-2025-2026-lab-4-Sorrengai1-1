package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO для оновлення типу робочого місця")
public class WorkspaceTypeUpdateRequest {

    @NotBlank(message = "Назва типу робочого місця є обов'язковою")
    @Size(min = 2, max = 150, message = "Назва типу має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    @Schema(description = "Назва типу робочого місця", example = "Private Office", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank(message = "Опис типу робочого місця є обов'язковим")
    @Size(min = 10, max = 2000, message = "Опис має містити від 10 до 2000 символів")
    @Schema(description = "Опис типу робочого місця", example = "Окремий кабінет для двох осіб з дверима, що зачиняються", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    public WorkspaceTypeUpdateRequest() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}