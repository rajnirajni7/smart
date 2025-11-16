package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.ScheduleDTO;
import com.rajnibhatia.smartbabysitting.model.BabysitterProfile;
import com.rajnibhatia.smartbabysitting.model.Schedule;
import com.rajnibhatia.smartbabysitting.repository.BabysitterProfileRepository;
import com.rajnibhatia.smartbabysitting.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final BabysitterProfileRepository sitterRepository;

    public ScheduleDTO addSchedule(ScheduleDTO dto) {

        BabysitterProfile b = sitterRepository.findById(dto.getBabysitterId())
                .orElseThrow(() -> new RuntimeException("Sitter not found"));

        Schedule s = Schedule.builder()
                .day(dto.getDay())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .babysitter(b)
                .build();

        scheduleRepository.save(s);

        dto.setId(s.getId());
        return dto;
    }

    // Controller-friendly method names
    public ScheduleDTO setSchedule(Long babysitterId, ScheduleDTO dto) {
        dto.setBabysitterId(babysitterId);
        return addSchedule(dto);
    }

    public java.util.List<ScheduleDTO> getScheduleForBabysitter(Long babysitterId) {
        java.util.List<ScheduleDTO> out = new java.util.ArrayList<>();
        for (Schedule s : scheduleRepository.findAll()) {
            if (s.getBabysitter() != null && s.getBabysitter().getId().equals(babysitterId)) {
                ScheduleDTO dto = new ScheduleDTO();
                dto.setId(s.getId());
                dto.setBabysitterId(babysitterId);
                dto.setDay(s.getDay());
                dto.setStartTime(s.getStartTime());
                dto.setEndTime(s.getEndTime());
                out.add(dto);
            }
        }
        return out;
    }
}

