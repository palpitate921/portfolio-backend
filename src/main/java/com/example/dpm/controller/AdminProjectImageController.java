package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.entity.ProjectImage;
import com.example.dpm.service.FileStorageService;
import com.example.dpm.service.ProjectService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/** 后台作品图片管理接口 */
@RestController
@RequestMapping("/api/admin/projects")
public class AdminProjectImageController {

    private final ProjectService projectService;
    private final FileStorageService fileStorageService;

    public AdminProjectImageController(ProjectService projectService,
                                       FileStorageService fileStorageService) {
        this.projectService = projectService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/{projectId}/images")
    public Result<List<ProjectImage>> listImages(@PathVariable Long projectId) {
        return Result.success(projectService.listImages(projectId));
    }

    /** 上传图片并关联到作品 */
    @PostMapping("/{projectId}/images")
    public Result<ProjectImage> uploadImage(@PathVariable Long projectId,
                                            @RequestParam("file") MultipartFile file) {
        String url = fileStorageService.store(file);
        return Result.success(projectService.addImage(projectId, url));
    }

    /** 填写 URL 方式添加图片 */
    @PostMapping("/{projectId}/images-url")
    public Result<ProjectImage> addImageByUrl(@PathVariable Long projectId,
                                              @RequestBody Map<String, String> body) {
        String url = body.get("imageUrl");
        if (url == null || url.isBlank()) {
            throw new com.example.dpm.common.BusinessException("图片地址不能为空");
        }
        return Result.success(projectService.addImage(projectId, url));
    }

    @DeleteMapping("/images/{imageId}")
    public Result<Void> deleteImage(@PathVariable Long imageId) {
        projectService.deleteImage(imageId);
        return Result.success();
    }
}
