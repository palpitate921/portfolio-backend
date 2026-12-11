package com.example.dpm.service;

import com.example.dpm.common.BusinessException;
import com.example.dpm.entity.Project;
import com.example.dpm.entity.ProjectImage;
import com.example.dpm.repository.ProjectImageRepository;
import com.example.dpm.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectImageRepository projectImageRepository;
    private final FileStorageService fileStorageService;

    public ProjectService(ProjectRepository projectRepository,
                          ProjectImageRepository projectImageRepository,
                          FileStorageService fileStorageService) {
        this.projectRepository = projectRepository;
        this.projectImageRepository = projectImageRepository;
        this.fileStorageService = fileStorageService;
    }

    public List<Project> listAll() {
        List<Project> projects = projectRepository.findAllByOrderBySortOrderAsc();
        for (Project p : projects) {
            p.setImages(projectImageRepository.findByProjectIdOrderBySortOrderAsc(p.getId()));
        }
        return projects;
    }

    public Project getById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new BusinessException("作品不存在"));
        project.setImages(projectImageRepository.findByProjectIdOrderBySortOrderAsc(id));
        return project;
    }

    @Transactional
    public Project create(Project project) {
        project.setId(null);
        project.setCreatedAt(LocalDateTime.now());
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, Project project) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new BusinessException("作品不存在"));
        existing.setTitle(project.getTitle());
        existing.setSummary(project.getSummary());
        existing.setTechStack(project.getTechStack());
        existing.setAchievement(project.getAchievement());
        existing.setContribution(project.getContribution());
        existing.setCoverImage(project.getCoverImage());
        existing.setSortOrder(project.getSortOrder());
        return projectRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        // 删除图片文件
        for (ProjectImage img : projectImageRepository.findByProjectIdOrderBySortOrderAsc(id)) {
            fileStorageService.delete(img.getImageUrl());
        }
        projectImageRepository.deleteByProjectId(id);
        projectRepository.deleteById(id);
    }

    // ---------- 作品图片 ----------
    public List<ProjectImage> listImages(Long projectId) {
        return projectImageRepository.findByProjectIdOrderBySortOrderAsc(projectId);
    }

    @Transactional
    public ProjectImage addImage(Long projectId, String imageUrl) {
        // 确认作品存在
        projectRepository.findById(projectId)
                .orElseThrow(() -> new BusinessException("作品不存在"));
        ProjectImage image = new ProjectImage();
        image.setProjectId(projectId);
        image.setImageUrl(imageUrl);
        image.setSortOrder(projectImageRepository.findByProjectIdOrderBySortOrderAsc(projectId).size());
        image.setCreatedAt(LocalDateTime.now());
        return projectImageRepository.save(image);
    }

    @Transactional
    public void deleteImage(Long imageId) {
        ProjectImage image = projectImageRepository.findById(imageId)
                .orElseThrow(() -> new BusinessException("图片不存在"));
        fileStorageService.delete(image.getImageUrl());
        projectImageRepository.deleteById(imageId);
    }
}
