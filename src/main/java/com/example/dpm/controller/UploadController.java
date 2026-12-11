package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.service.FileStorageService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 后台图片上传接口（需 Bearer Token）
 */
@RestController
@RequestMapping("/api/admin/upload")
public class UploadController {

    private final FileStorageService fileStorageService;

    public UploadController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping
    public Result<Map<String, String>> upload(@RequestParam("file") MultipartFile file) {
        String url = fileStorageService.store(file);
        // 前端展示需要完整 URL（后端与前端不同端口）
        return Result.success(Map.of("url", url, "fullUrl", "http://localhost:18081" + url));
    }
}
