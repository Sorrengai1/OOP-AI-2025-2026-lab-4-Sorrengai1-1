package ua.opnu.labwork3.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.opnu.labwork3.entity.Coworking;
import ua.opnu.labwork3.entity.Workspace;
import ua.opnu.labwork3.repository.CoworkingRepository;
import ua.opnu.labwork3.repository.WorkspaceRepository;

import java.util.List;

@Service
@Transactional
public class CoworkingService {
    private final CoworkingRepository coworkingRepository;
    private final WorkspaceRepository workspaceRepository;

    public CoworkingService(CoworkingRepository coworkingRepository,
                            WorkspaceRepository workspaceRepository) {
        this.coworkingRepository = coworkingRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public List<Coworking> getAllCoworkings() {
        return coworkingRepository.findAll();
    }

    public Coworking getCoworkingById(Long id) {
        return coworkingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coworking not found with id: " + id));
    }

    public Coworking createCoworking(Coworking coworking) {
        return coworkingRepository.save(coworking);
    }

    public Coworking updateCoworking(Long id, Coworking details) {
        Coworking coworking = getCoworkingById(id);
        coworking.setName(details.getName());
        coworking.setCity(details.getCity());
        coworking.setAddress(details.getAddress());
        return coworkingRepository.save(coworking);
    }

    public void deleteCoworking(Long id) {
        coworkingRepository.deleteById(id);
    }

    public List<Workspace> getWorkspacesByCoworkingId(Long coworkingId) {
        return workspaceRepository.findByCoworkingId(coworkingId);
    }

    public List<Coworking> searchCoworkings(String query) {
        return coworkingRepository.findByNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrAddressContainingIgnoreCase(
                query, query, query);
    }

    public long getCount() {
        return coworkingRepository.count();
    }
}