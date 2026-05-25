package ua.opnu.labwork3.dto;

import jakarta.validation.constraints.*;
import ua.opnu.labwork3.entity.WorkspaceStatus;

public class WorkspaceCreateRequest {

    @NotBlank(message = "Назва не може бути порожньою")
    @Size(min = 2, max = 150, message = "Назва має містити від 2 до 150 символів")
    @Pattern(regexp = ".*\\S.*", message = "Назва не може складатися лише з пробілів")
    private String name;

    @NotNull(message = "Місткість обов'язкова")
    @Positive(message = "Місткість має бути додатним числом")
    private Integer capacity;

    @NotNull(message = "Статус обов'язковий")
    private WorkspaceStatus status;

    public WorkspaceCreateRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }
}
