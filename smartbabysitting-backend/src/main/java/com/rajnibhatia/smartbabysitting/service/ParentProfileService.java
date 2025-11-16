package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.ParentProfileDTO;
import com.rajnibhatia.smartbabysitting.model.ParentProfile;
import com.rajnibhatia.smartbabysitting.repository.ParentProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParentProfileService {

    private final ParentProfileRepository parentRepository;

    public ParentProfileDTO getParent(Long id) {
        ParentProfile p = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        ParentProfileDTO dto = new ParentProfileDTO();
        dto.setId(p.getId());
        dto.setUserId(p.getUser().getId());
        dto.setPhone(p.getPhone());
        dto.setAddress(p.getAddress());
        dto.setAbout(p.getAbout());
        return dto;
    }

    public ParentProfileDTO updateParent(Long id, ParentProfileDTO update) {
        ParentProfile p = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        p.setPhone(update.getPhone());
        p.setAddress(update.getAddress());
        p.setAbout(update.getAbout());

        parentRepository.save(p);

        return update;
    }

    // Accept entity-based update as some controllers send ParentProfile directly
    public ParentProfileDTO updateParent(Long id, ParentProfile updateEntity) {
        ParentProfile p = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        p.setPhone(updateEntity.getPhone());
        p.setAddress(updateEntity.getAddress());
        p.setAbout(updateEntity.getAbout());
        parentRepository.save(p);

        ParentProfileDTO dto = new ParentProfileDTO();
        dto.setId(p.getId());
        dto.setUserId(p.getUser() != null ? p.getUser().getId() : null);
        dto.setPhone(p.getPhone());
        dto.setAddress(p.getAddress());
        dto.setAbout(p.getAbout());
        return dto;
    }

    // Backwards compat wrapper
    public ParentProfileDTO getParentById(Long id) {
        return getParent(id);
    }
}
