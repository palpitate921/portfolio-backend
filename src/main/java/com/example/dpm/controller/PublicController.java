package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.entity.Experience;
import com.example.dpm.entity.Profile;
import com.example.dpm.entity.Project;
import com.example.dpm.entity.Skill;
import com.example.dpm.service.ExperienceService;
import com.example.dpm.service.ProfileService;
import com.example.dpm.service.ProjectService;
import com.example.dpm.service.SkillService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 前台公开接口：无需登录即可访问
 */
@RestController
@RequestMapping("/api/portfolio")
public class PublicController {

    private final ProfileService profileService;
    private final ProjectService projectService;
    private final SkillService skillService;
    private final ExperienceService experienceService;

    public PublicController(ProfileService profileService,
                            ProjectService projectService,
                            SkillService skillService,
                            ExperienceService experienceService) {
        this.profileService = profileService;
        this.projectService = projectService;
        this.skillService = skillService;
        this.experienceService = experienceService;
    }

    @GetMapping("/profile")
    public Result<Profile> getProfile() {
        return Result.success(profileService.getProfile());
    }

    @GetMapping("/projects")
    public Result<java.util.List<Project>> getProjects() {
        return Result.success(projectService.listAll());
    }

    @GetMapping("/skills")
    public Result<java.util.List<Skill>> getSkills() {
        return Result.success(skillService.listAll());
    }

    @GetMapping("/experiences")
    public Result<java.util.List<Experience>> getExperiences() {
        return Result.success(experienceService.listAll());
    }

    /** 一次性获取首页所需的全部数据 */
    @GetMapping("/all")
    public Result<Map<String, Object>> getAll() {
        return Result.success(Map.of(
                "profile", profileService.getProfile(),
                "projects", projectService.listAll(),
                "skills", skillService.listAll(),
                "experiences", experienceService.listAll()
        ));
    }
}
