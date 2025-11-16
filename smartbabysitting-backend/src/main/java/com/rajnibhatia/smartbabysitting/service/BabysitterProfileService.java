package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.BabysitterProfileDTO;
import com.rajnibhatia.smartbabysitting.model.BabysitterProfile;
import com.rajnibhatia.smartbabysitting.repository.BabysitterProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BabysitterProfileService {

    private final BabysitterProfileRepository sitterRepository;

    public BabysitterProfileDTO getSitter(Long id) {
        BabysitterProfile b = sitterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sitter not found"));

        BabysitterProfileDTO dto = new BabysitterProfileDTO();
        dto.setId(b.getId());
        dto.setUserId(b.getUser().getId());
        dto.setBio(b.getBio());
        dto.setExperience(b.getExperience());
        dto.setHourlyRate(b.getHourlyRate());
        dto.setLocation(b.getLocation());
        dto.setMaxChildrenAllowed(b.getMaxChildrenAllowed());
        dto.setApproved(b.isApproved());
        return dto;
    }

    public BabysitterProfileDTO update(Long id, BabysitterProfileDTO update) {
        BabysitterProfile b = sitterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        b.setBio(update.getBio());
        b.setExperience(update.getExperience());
        b.setHourlyRate(update.getHourlyRate());
        b.setLocation(update.getLocation());
        b.setMaxChildrenAllowed(update.getMaxChildrenAllowed());

        sitterRepository.save(b);
        return update;
    }

    // Backwards compatible / controller-friendly method names
    public java.util.List<BabysitterProfileDTO> getAllBabysitters() {
        java.util.List<BabysitterProfileDTO> out = new java.util.ArrayList<>();
        for (BabysitterProfile b : sitterRepository.findAll()) {
            BabysitterProfileDTO dto = new BabysitterProfileDTO();
            dto.setId(b.getId());
            dto.setUserId(b.getUser() != null ? b.getUser().getId() : null);
            dto.setBio(b.getBio());
            dto.setExperience(b.getExperience());
            dto.setHourlyRate(b.getHourlyRate());
            dto.setLocation(b.getLocation());
            dto.setMaxChildrenAllowed(b.getMaxChildrenAllowed());
            dto.setApproved(b.isApproved());
            out.add(dto);
        }
        return out;
    }

    public BabysitterProfileDTO getBabysitterById(Long id) {
        return getSitter(id);
    }

    public BabysitterProfileDTO updateBabysitter(Long id, BabysitterProfile update) {
        BabysitterProfileDTO dto = update(id, new BabysitterProfileDTO());
        // copy fields from entity update into dto and persist
        BabysitterProfile b = sitterRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        b.setBio(update.getBio());
        b.setExperience(update.getExperience());
        b.setHourlyRate(update.getHourlyRate());
        b.setLocation(update.getLocation());
        b.setMaxChildrenAllowed(update.getMaxChildrenAllowed());
        sitterRepository.save(b);
        return getSitter(id);
    }

    public java.util.List<BabysitterProfileDTO> filterBabysitters(String location, Integer minExperience, Double maxRate) {
        java.util.List<BabysitterProfileDTO> all = getAllBabysitters();
        java.util.stream.Stream<BabysitterProfileDTO> s = all.stream();
        if (location != null) s = s.filter(d -> d.getLocation() != null && d.getLocation().contains(location));
        if (minExperience != null) s = s.filter(d -> d.getExperience() >= minExperience);
        if (maxRate != null) s = s.filter(d -> d.getHourlyRate() <= maxRate);
        return s.collect(java.util.stream.Collectors.toList());
    }

    public void approveBabysitter(Long id) {
        BabysitterProfile b = sitterRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        b.setApproved(true);
        sitterRepository.save(b);
    }

    public void suspendBabysitter(Long id) {
        BabysitterProfile b = sitterRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        b.setApproved(false);
        sitterRepository.save(b);
    }
}
