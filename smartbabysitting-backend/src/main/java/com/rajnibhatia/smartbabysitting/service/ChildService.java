package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.ChildDTO;
import com.rajnibhatia.smartbabysitting.model.Child;
import com.rajnibhatia.smartbabysitting.model.ParentProfile;
import com.rajnibhatia.smartbabysitting.repository.ChildRepository;
import com.rajnibhatia.smartbabysitting.repository.ParentProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChildService {

    private final ChildRepository childRepository;
    private final ParentProfileRepository parentRepository;

    public ChildDTO createChild(ChildDTO dto) {
        ParentProfile parent = parentRepository.findById(dto.getParentId())
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        Child child = Child.builder()
                .name(dto.getName())
                .age(dto.getAge())
                .nature(dto.getNature())
                .parent(parent)
                .build();

        childRepository.save(child);

        dto.setId(child.getId());
        return dto;
    }

    // Controller-friendly methods
    public ChildDTO addChild(Long parentId, Child child) {
        ParentProfile parent = parentRepository.findById(parentId).orElseThrow(() -> new RuntimeException("Parent not found"));
        child.setParent(parent);
        childRepository.save(child);
        ChildDTO dto = new ChildDTO();
        dto.setId(child.getId());
        dto.setName(child.getName());
        dto.setAge(child.getAge());
        dto.setNature(child.getNature());
        dto.setParentId(parent.getId());
        return dto;
    }

    public ChildDTO updateChild(Long childId, Child update) {
        Child c = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        c.setName(update.getName());
        c.setAge(update.getAge());
        c.setNature(update.getNature());
        childRepository.save(c);
        ChildDTO dto = new ChildDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setAge(c.getAge());
        dto.setNature(c.getNature());
        dto.setParentId(c.getParent() != null ? c.getParent().getId() : null);
        return dto;
    }

    public void deleteChild(Long childId) {
        childRepository.deleteById(childId);
    }

    public java.util.List<ChildDTO> getChildrenByParent(Long parentId) {
        java.util.List<ChildDTO> out = new java.util.ArrayList<>();
        for (Child c : childRepository.findAll()) {
            if (c.getParent() != null && c.getParent().getId().equals(parentId)) {
                ChildDTO dto = new ChildDTO();
                dto.setId(c.getId());
                dto.setName(c.getName());
                dto.setAge(c.getAge());
                dto.setNature(c.getNature());
                dto.setParentId(parentId);
                out.add(dto);
            }
        }
        return out;
    }

    public ChildDTO getChildById(Long childId) {
        Child c = childRepository.findById(childId).orElseThrow(() -> new RuntimeException("Child not found"));
        ChildDTO dto = new ChildDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setAge(c.getAge());
        dto.setNature(c.getNature());
        dto.setParentId(c.getParent() != null ? c.getParent().getId() : null);
        return dto;
    }
}
