package ua.opnu.labwork3.dto;

import jakarta.validation.constraints.*;
import ua.opnu.labwork3.entity.BookingStatus;
import java.time.LocalDateTime;

public class BookingUpdateRequest {

    @NotNull(message = "Час початку бронювання є обов'язковим")
    @Future(message = "Час початку не може бути в минулому")
    private LocalDateTime startTime;

    @NotNull(message = "Час закінчення бронювання є обов'язковим")
    @Future(message = "Час закінчення не може бути в минулому")
    private LocalDateTime endTime;

    @NotNull(message = "Статус бронювання є обов'язковим")
    private BookingStatus status;

    public BookingUpdateRequest() {}

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @AssertTrue(message = "Час закінчення має бути після часу початку")
    public boolean isEndTimeAfterStartTime() {
        if (startTime == null || endTime == null) return true;
        return endTime.isAfter(startTime);
    }

    @AssertTrue(message = "Тривалість бронювання не може бути меншою за 15 хвилин")
    public boolean isMinimumDuration() {
        if (startTime == null || endTime == null) return true;
        return endTime.isAfter(startTime.plusMinutes(14));
    }

    @AssertTrue(message = "Тривалість бронювання не може перевищувати 12 годин")
    public boolean isMaximumDuration() {
        if (startTime == null || endTime == null) return true;
        return endTime.isBefore(startTime.plusHours(12).plusSeconds(1));
    }
}