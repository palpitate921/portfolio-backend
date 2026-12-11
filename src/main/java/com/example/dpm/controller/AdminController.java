package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.entity.Profile;
import com.example.dpm.entity.Project;
import com.example.dpm.entity.Skill;
import com.example.dpm.service.ProfileService;
import com.example.dpm.service.ProjectService;
import com.example.dpm.service.SkillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 后台管理接口：需要 Bearer Token 认证（由 SecurityFilter 拦截）
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ProfileService profileService;
    private final ProjectService projectService;
    private final SkillService skillService;

    public AdminController(ProfileService profileService,
                           ProjectService projectService,
                           SkillService skillService) {
        this.profileService = profileService;
        this.projectService = projectService;
        this.skillService = skillService;
    }

    // ---------- 仪表盘 ----------
    @GetMapping("/stats")
    public Result<Map<String, Object>> stats() {
        return Result.success(Map.of(
                "projects", projectService.listAll().size(),
                "skills", skillService.listAll().size()
        ));
    }

    // ---------- 个人信息 ----------
    @GetMapping("/profile")
    public Result<Profile> getProfile() {
        return Result.success(profileService.getProfile());
    }

    @PutMapping("/profile")
    public Result<Profile> saveProfile(@RequestBody Profile profile) {
        return Result.success(profileService.saveProfile(profile));
    }

    // ---------- 作品管理 ----------
    @GetMapping("/projects")
    public Result<List<Project>> listProjects() {
        return Result.success(projectService.listAll());
    }

    @PostMapping("/projects")
    public Result<Project> createProject(@RequestBody Project project) {
        return Result.success(projectService.create(project));
    }

    @PutMapping("/projects/{id}")
    public Result<Project> updateProject(@PathVariable Long id, @RequestBody Project project) {
        return Result.success(projectService.update(id, project));
    }

    @DeleteMapping("/projects/{id}")
    public Result<Void> deleteProject(@PathVariable Long id) {
        projectService.delete(id);
        return Result.success();
    }

    // ---------- 技能管理 ----------
    @GetMapping("/skills")
    public Result<List<Skill>> listSkills() {
        return Result.success(skillService.listAll());
    }

    @PostMapping("/skills")
    public Result<Skill> createSkill(@RequestBody Skill skill) {
        return Result.success(skillService.create(skill));
    }

    @PutMapping("/skills/{id}")
    public Result<Skill> updateSkill(@PathVariable Long id, @RequestBody Skill skill) {
        return Result.success(skillService.update(id, skill));
    }

    @DeleteMapping("/skills/{id}")
    public Result<Void> deleteSkill(@PathVariable Long id) {
        skillService.delete(id);
        return Result.success();
    }
}
