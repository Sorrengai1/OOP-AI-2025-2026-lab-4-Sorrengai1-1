package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO відповіді з даними типу робочого місця")
public class WorkspaceTypeResponse {

    @Schema(description = "Унікальний ідентифікатор типу", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Назва типу", example = "Open Space")
    private String name;

    @Schema(description = "Опис типу", example = "Велика кімната з вільним плануванням")
    private String description;

    public WorkspaceTypeResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}