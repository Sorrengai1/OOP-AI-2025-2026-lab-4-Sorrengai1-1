package ua.opnu.labwork3.dto;

import jakarta.validation.constraints.*;
import ua.opnu.labwork3.entity.WorkspaceStatus;

public class WorkspaceUpdateRequest {

    @NotBlank
    @Size(min = 2, max = 150)
    @Pattern(regexp = ".*\\S.*")
    private String name;

    @NotNull
    @Positive
    private Integer capacity;

    @NotNull
    private WorkspaceStatus status;

    public WorkspaceUpdateRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }
}