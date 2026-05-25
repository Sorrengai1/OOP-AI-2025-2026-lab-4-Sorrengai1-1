package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO відповіді з даними коворкінгу")
public class CoworkingResponse {

    @Schema(description = "Унікальний ідентифікатор коворкінгу", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Назва коворкінгу", example = "Creative Hub")
    private String name;

    @Schema(description = "Місто розташування", example = "Київ")
    private String city;

    @Schema(description = "Адреса коворкінгу", example = "вул. Хрещатик, 22")
    private String address;

    public CoworkingResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}