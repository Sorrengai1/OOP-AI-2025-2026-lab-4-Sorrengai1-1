package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.entity.WorkspaceStatus;

@Schema(description = "DTO відповіді з даними робочого місця")
public class WorkspaceResponse {

    @Schema(description = "Унікальний ідентифікатор робочого місця", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Назва робочого місця", example = "Open Space 1")
    private String name;

    @Schema(description = "Місткість робочого місця", example = "5")
    private Integer capacity;

    @Schema(description = "Статус робочого місця", allowableValues = {"AVAILABLE", "OCCUPIED", "MAINTENANCE"}, example = "AVAILABLE")
    private WorkspaceStatus status;

    public WorkspaceResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }
}