package com.example.dpm.service;

import com.example.dpm.common.BusinessException;
import com.example.dpm.dto.LoginRequest;
import com.example.dpm.dto.LoginResponse;
import com.example.dpm.entity.SysUser;
import com.example.dpm.repository.SysUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final SysUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(SysUserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       TokenService tokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public LoginResponse login(LoginRequest request) {
        SysUser user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException("用户名或密码错误"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        String token = tokenService.createToken(user.getUsername());
        return new LoginResponse(token, user.getUsername());
    }

    public void logout(String token) {
        tokenService.invalidate(token);
    }

    /** 修改管理员账号名（需验证原密码，且新账号名不能与其他用户重复） */
    public String changeUsername(String newUsername, String password) {
        if (newUsername == null || newUsername.isBlank()) {
            throw new BusinessException("新账号名不能为空");
        }
        newUsername = newUsername.trim();
        if (newUsername.length() > 50) {
            throw new BusinessException("账号名不能超过 50 个字符");
        }

        SysUser current = userRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new BusinessException("管理员账号不存在"));
        if (!passwordEncoder.matches(password, current.getPassword())) {
            throw new BusinessException("原密码错误");
        }

        if (current.getUsername().equals(newUsername)) {
            return current.getUsername();
        }
        if (userRepository.findByUsername(newUsername).isPresent()) {
            throw new BusinessException("该账号名已被使用");
        }

        current.setUsername(newUsername);
        userRepository.save(current);
        return newUsername;
    }
}
