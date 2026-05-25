package ua.opnu.labwork3.dto;

import jakarta.validation.constraints.*;

public class WorkspaceTypeUpdateRequest {

    @NotBlank(message = "Назва типу робочого місця є обов'язковою")
    @Size(min = 2, max = 150, message = "Назва типу має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    private String name;

    @NotBlank(message = "Опис типу робочого місця є обов'язковим")
    @Size(min = 10, max = 2000, message = "Опис має містити від 10 до 2000 символів")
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