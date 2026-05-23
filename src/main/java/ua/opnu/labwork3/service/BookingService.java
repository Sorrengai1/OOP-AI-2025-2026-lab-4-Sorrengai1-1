package ua.opnu.labwork3.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ua.opnu.labwork3.entity.Booking;
import ua.opnu.labwork3.entity.BookingStatus;
import ua.opnu.labwork3.entity.User;
import ua.opnu.labwork3.entity.Workspace;
import ua.opnu.labwork3.repository.BookingRepository;
import ua.opnu.labwork3.repository.UserRepository;
import ua.opnu.labwork3.repository.WorkspaceRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          WorkspaceRepository workspaceRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Booking not found with id: " + id));
    }

    public Booking createBooking(Booking booking, Long userId, Long workspaceId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found with id: " + userId));

        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Workspace not found with id: " + workspaceId));

        booking.setUser(user);
        booking.setWorkspace(workspace);

        if (booking.getStatus() == null) {
            booking.setStatus(BookingStatus.ACTIVE);
        }

        if (booking.getStartTime() != null && booking.getEndTime() != null) {
            if (booking.getEndTime().isBefore(booking.getStartTime())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "End time cannot be before start time");
            }
        }

        return bookingRepository.save(booking);
    }

    public Booking updateBooking(Long id, Booking details) {
        Booking booking = getBookingById(id);

        if (details.getStartTime() != null) {
            booking.setStartTime(details.getStartTime());
        }
        if (details.getEndTime() != null) {
            booking.setEndTime(details.getEndTime());
        }
        if (details.getStatus() != null) {
            booking.setStatus(details.getStatus());
        }

        if (booking.getStartTime() != null && booking.getEndTime() != null) {
            if (booking.getEndTime().isBefore(booking.getStartTime())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "End time cannot be before start time");
            }
        }

        return bookingRepository.save(booking);
    }

    public void cancelBooking(Long id) {
        Booking booking = getBookingById(id);
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "User not found with id: " + userId);
        }
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getActiveBookings() {
        return bookingRepository.findByStatus(BookingStatus.ACTIVE);
    }

    public long getActiveBookingsCount() {
        return bookingRepository.countByStatus(BookingStatus.ACTIVE);
    }

    public Map<Long, Long> getBookingsPerCoworking() {
        List<Object[]> results = bookingRepository.countBookingsPerCoworking();
        return results.stream()
                .filter(arr -> arr[0] != null) // Відфільтровуємо null значення
                .collect(Collectors.toMap(
                        arr -> (Long) arr[0],
                        arr -> (Long) arr[1]
                ));
    }

    public List<Booking> getBookingsByWorkspace(Long workspaceId) {
        if (!workspaceRepository.existsById(workspaceId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Workspace not found with id: " + workspaceId);
        }
        return bookingRepository.findByWorkspaceId(workspaceId);
    }
}