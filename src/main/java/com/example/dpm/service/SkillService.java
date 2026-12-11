package com.example.dpm.service;

import com.example.dpm.common.BusinessException;
import com.example.dpm.entity.Skill;
import com.example.dpm.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public List<Skill> listAll() {
        return skillRepository.findAllByOrderBySortOrderAsc();
    }

    public Skill getById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new BusinessException("技能不存在"));
    }

    @Transactional
    public Skill create(Skill skill) {
        skill.setId(null);
        return skillRepository.save(skill);
    }

    @Transactional
    public Skill update(Long id, Skill skill) {
        Skill existing = getById(id);
        existing.setName(skill.getName());
        existing.setCategory(skill.getCategory());
        existing.setSortOrder(skill.getSortOrder());
        return skillRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        skillRepository.deleteById(id);
    }
}
