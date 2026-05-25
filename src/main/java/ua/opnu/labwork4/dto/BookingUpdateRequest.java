package ua.opnu.labwork4.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import ua.opnu.labwork4.entity.BookingStatus;
import java.time.LocalDateTime;

@Schema(description = "DTO для оновлення бронювання")
public class BookingUpdateRequest {

    @NotNull(message = "Час початку бронювання є обов'язковим")
    @Future(message = "Час початку не може бути в минулому")
    @Schema(description = "Час початку бронювання", example = "2026-05-25T14:00:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime startTime;

    @NotNull(message = "Час закінчення бронювання є обов'язковим")
    @Future(message = "Час закінчення не може бути в минулому")
    @Schema(description = "Час закінчення бронювання", example = "2026-05-25T16:00:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime endTime;

    @NotNull(message = "Статус бронювання є обов'язковим")
    @Schema(description = "Статус бронювання", allowableValues = {"ACTIVE", "CANCELLED", "FINISHED"}, example = "CANCELLED", requiredMode = Schema.RequiredMode.REQUIRED)
    private BookingStatus status;

    public BookingUpdateRequest() {}

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @AssertTrue(message = "Час закінчення має бути після часу початку")
    @Schema(hidden = true)
    public boolean isEndTimeAfterStartTime() {
        if (startTime == null || endTime == null) return true;
        return endTime.isAfter(startTime);
    }

    @AssertTrue(message = "Тривалість бронювання не може бути меншою за 15 хвилин")
    @Schema(hidden = true)
    public boolean isMinimumDuration() {
        if (startTime == null || endTime == null) return true;
        return endTime.isAfter(startTime.plusMinutes(14));
    }

    @AssertTrue(message = "Тривалість бронювання не може перевищувати 12 годин")
    @Schema(hidden = true)
    public boolean isMaximumDuration() {
        if (startTime == null || endTime == null) return true;
        return endTime.isBefore(startTime.plusHours(12).plusSeconds(1));
    }
}