package com.example.dpm.service;

import com.example.dpm.common.BusinessException;
import com.example.dpm.entity.Experience;
import com.example.dpm.repository.ExperienceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    public ExperienceService(ExperienceRepository experienceRepository) {
        this.experienceRepository = experienceRepository;
    }

    public List<Experience> listAll() {
        return experienceRepository.findAllByOrderBySortOrderAsc();
    }

    public Experience getById(Long id) {
        return experienceRepository.findById(id)
                .orElseThrow(() -> new BusinessException("经历不存在"));
    }

    @Transactional
    public Experience create(Experience experience) {
        experience.setId(null);
        experience.setCreatedAt(LocalDateTime.now());
        if (experience.getSortOrder() == null) experience.setSortOrder(0);
        if (experience.getType() == null || experience.getType().isBlank()) experience.setType("项目经历");
        return experienceRepository.save(experience);
    }

    @Transactional
    public Experience update(Long id, Experience data) {
        Experience existing = getById(id);
        existing.setType(data.getType());
        existing.setTitle(data.getTitle());
        existing.setRole(data.getRole());
        existing.setOrganization(data.getOrganization());
        existing.setStartDate(data.getStartDate());
        existing.setEndDate(data.getEndDate());
        existing.setDescription(data.getDescription());
        if (data.getSortOrder() != null) existing.setSortOrder(data.getSortOrder());
        return experienceRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        experienceRepository.deleteById(id);
    }
}
