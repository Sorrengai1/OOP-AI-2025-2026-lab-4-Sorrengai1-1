package ua.opnu.labwork4.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork4.dto.*;
import ua.opnu.labwork4.entity.User;
import ua.opnu.labwork4.exception.DuplicateResourceException;
import ua.opnu.labwork4.exception.ResourceNotFoundException;
import ua.opnu.labwork4.exception.ConflictOperationException;
import ua.opnu.labwork4.repository.BookingRepository;
import ua.opnu.labwork4.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;

    public UserService(UserRepository userRepository, BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
    }

    private UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        return response;
    }

    private User toEntity(UserCreateRequest request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        return user;
    }

    private void updateEntity(User user, UserUpdateRequest request) {
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
    }

    public UserResponse createUser(UserCreateRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email вже використовується: " + request.getEmail());
        }
        User user = toEntity(request);
        return toResponse(userRepository.save(user));
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Користувача з id " + id + " не знайдено"));
        return toResponse(user);
    }

    public UserResponse updateUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Користувача з id " + id + " не знайдено"));
        if (!user.getEmail().equals(request.getEmail()) &&
                userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email вже використовується іншим користувачем: " + request.getEmail());
        }
        updateEntity(user, request);
        return toResponse(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Користувача з id " + id + " не знайдено"));
        boolean hasActiveBookings = bookingRepository.findByUserId(id).stream()
                .anyMatch(b -> b.getStatus() == ua.opnu.labwork4.entity.BookingStatus.ACTIVE);
        if (hasActiveBookings) {
            throw new ConflictOperationException("Неможливо видалити користувача: він має активні бронювання");
        }
        userRepository.deleteById(id);
    }

    public List<UserResponse> searchUsers(String query) {
        return userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(query, query, query)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    // Новий метод для AnalyticsController
    public long getCount() {
        return userRepository.count();
    }
}