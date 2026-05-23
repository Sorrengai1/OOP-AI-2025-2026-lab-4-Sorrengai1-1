package ua.opnu.labwork3.repository;

import ua.opnu.labwork3.entity.Booking;
import ua.opnu.labwork3.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByWorkspaceId(Long workspaceId);
    List<Booking> findByStatus(BookingStatus status);
    long countByStatus(BookingStatus status);

    @Query("SELECT b.workspace.coworking.id, COUNT(b) FROM Booking b GROUP BY b.workspace.coworking.id")
    List<Object[]> countBookingsPerCoworking();
}