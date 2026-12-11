package com.example.dpm.repository;

import com.example.dpm.entity.ProjectImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectImageRepository extends JpaRepository<ProjectImage, Long> {
    List<ProjectImage> findByProjectIdOrderBySortOrderAsc(Long projectId);

    void deleteByProjectId(Long projectId);
}
