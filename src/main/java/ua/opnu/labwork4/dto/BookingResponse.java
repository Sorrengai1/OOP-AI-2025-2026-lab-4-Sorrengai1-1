package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork4.entity.BookingStatus;
import java.time.LocalDateTime;

@Schema(description = "DTO відповіді з даними бронювання")
public class BookingResponse {

    @Schema(description = "Унікальний ідентифікатор бронювання", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Час початку бронювання", example = "2026-05-25T10:00:00")
    private LocalDateTime startTime;

    @Schema(description = "Час закінчення бронювання", example = "2026-05-25T12:00:00")
    private LocalDateTime endTime;

    @Schema(description = "Статус бронювання", allowableValues = {"ACTIVE", "CANCELLED", "FINISHED"}, example = "ACTIVE")
    private BookingStatus status;

    public BookingResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
}