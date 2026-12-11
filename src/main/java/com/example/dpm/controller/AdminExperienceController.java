package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.entity.Experience;
import com.example.dpm.service.ExperienceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** 后台经历管理接口 */
@RestController
@RequestMapping("/api/admin/experiences")
public class AdminExperienceController {

    private final ExperienceService experienceService;

    public AdminExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @GetMapping
    public Result<List<Experience>> list() {
        return Result.success(experienceService.listAll());
    }

    @PostMapping
    public Result<Experience> create(@RequestBody Experience experience) {
        return Result.success(experienceService.create(experience));
    }

    @PutMapping("/{id}")
    public Result<Experience> update(@PathVariable Long id, @RequestBody Experience experience) {
        return Result.success(experienceService.update(id, experience));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        experienceService.delete(id);
        return Result.success();
    }
}
