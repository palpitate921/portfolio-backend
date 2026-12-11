package com.example.dpm.controller;

import com.example.dpm.common.Result;
import com.example.dpm.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** 后台账号设置：修改登录账号名 */
@RestController
@RequestMapping("/api/admin/account")
public class AdminAccountController {

    private final AuthService authService;

    public AdminAccountController(AuthService authService) {
        this.authService = authService;
    }

    @PutMapping("/username")
    public Result<Map<String, String>> changeUsername(@RequestBody Map<String, String> body) {
        String username = authService.changeUsername(body.get("newUsername"), body.get("password"));
        return Result.success(Map.of("username", username));
    }
}
