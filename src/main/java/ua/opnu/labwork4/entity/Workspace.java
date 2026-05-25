package ua.opnu.labwork4.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "workspaces")
public class Workspace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer capacity;

    @Enumerated(EnumType.STRING)
    private WorkspaceStatus status;

    @ManyToOne
    @JoinColumn(name = "coworking_id")
    @JsonIgnore
    private Coworking coworking;

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "workspace_workspace_type",
            joinColumns = @JoinColumn(name = "workspace_id"),
            inverseJoinColumns = @JoinColumn(name = "workspace_type_id")
    )
    private List<WorkspaceType> types = new ArrayList<>();

    public Workspace() {}

    public Workspace(String name, Integer capacity, WorkspaceStatus status) {
        this.name = name;
        this.capacity = capacity;
        this.status = status;
    }

    // Геттери та сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }
    public Coworking getCoworking() { return coworking; }
    public void setCoworking(Coworking coworking) { this.coworking = coworking; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    public List<WorkspaceType> getTypes() { return types; }
    public void setTypes(List<WorkspaceType> types) { this.types = types; }
}