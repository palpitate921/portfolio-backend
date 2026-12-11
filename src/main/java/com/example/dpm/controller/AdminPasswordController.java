package com.example.dpm.controller;

import com.example.dpm.common.BusinessException;
import com.example.dpm.common.Result;
import com.example.dpm.entity.SysUser;
import com.example.dpm.repository.SysUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/password")
public class AdminPasswordController {
    private final SysUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminPasswordController(SysUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/change")
    public Result<Void> change(@RequestBody Map<String, String> body) {
        String oldPassword = body.get("oldPassword");
        String newPassword = body.get("newPassword");
        if (oldPassword == null || newPassword == null || newPassword.isBlank()) {
            throw new BusinessException("密码不能为空");
        }
        SysUser user = userRepository.findByUsername("admin")
                .orElseThrow(() -> new BusinessException("用户不存在"));
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BusinessException("原密码错误");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return Result.success();
    }
}