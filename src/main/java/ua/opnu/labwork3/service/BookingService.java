package ua.opnu.labwork3.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork3.dto.*;
import ua.opnu.labwork3.entity.Booking;
import ua.opnu.labwork3.entity.BookingStatus;
import ua.opnu.labwork3.entity.User;
import ua.opnu.labwork3.entity.Workspace;
import ua.opnu.labwork3.exception.ConflictOperationException;
import ua.opnu.labwork3.exception.ResourceNotFoundException;
import ua.opnu.labwork3.repository.BookingRepository;
import ua.opnu.labwork3.repository.UserRepository;
import ua.opnu.labwork3.repository.WorkspaceRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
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

    private BookingResponse toResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setStartTime(booking.getStartTime());
        response.setEndTime(booking.getEndTime());
        response.setStatus(booking.getStatus());
        return response;
    }

    private Booking toEntity(BookingCreateRequest request) {
        Booking booking = new Booking();
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setStatus(request.getStatus());
        return booking;
    }

    private void updateEntity(Booking booking, BookingUpdateRequest request) {
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setStatus(request.getStatus());
    }

    // Бізнес-правило 2 та 3: перевірка існування зв'язаних сутностей та дублювання активних бронювань
    public BookingResponse createBooking(BookingCreateRequest request, Long userId, Long workspaceId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Користувача з id " + userId + " не знайдено"));
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new ResourceNotFoundException("Робоче місце з id " + workspaceId + " не знайдено"));

        // Перевірка на конфлікт часу для того ж робочого місця (активні бронювання)
        boolean conflict = bookingRepository.findByWorkspaceId(workspaceId).stream()
                .filter(b -> b.getStatus() == BookingStatus.ACTIVE)
                .anyMatch(b -> request.getStartTime().isBefore(b.getEndTime()) &&
                        request.getEndTime().isAfter(b.getStartTime()));
        if (conflict) {
            throw new ConflictOperationException("Робоче місце вже заброньоване на цей час");
        }

        // Бізнес-правило 5: дати вже перевірені через @AssertTrue в DTO
        Booking booking = toEntity(request);
        booking.setUser(user);
        booking.setWorkspace(workspace);
        return toResponse(bookingRepository.save(booking));
    }

    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання з id " + id + " не знайдено"));
        return toResponse(booking);
    }

    public BookingResponse updateBooking(Long id, BookingUpdateRequest request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання з id " + id + " не знайдено"));
        updateEntity(booking, request);
        return toResponse(bookingRepository.save(booking));
    }

    public void cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Бронювання з id " + id + " не знайдено"));
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    public List<BookingResponse> getActiveBookings() {
        return bookingRepository.findByStatus(BookingStatus.ACTIVE).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<BookingResponse> getBookingsByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Користувача з id " + userId + " не знайдено");
        }
        return bookingRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // Аналітика: кількість бронювань по коворкінгах
    public Map<Long, Long> getBookingsPerCoworking() {
        List<Object[]> results = bookingRepository.countBookingsPerCoworking();
        return results.stream().collect(Collectors.toMap(
                arr -> (Long) arr[0],
                arr -> (Long) arr[1]
        ));
    }

    public long getActiveBookingsCount() {
        return bookingRepository.countByStatus(BookingStatus.ACTIVE);
    }
}