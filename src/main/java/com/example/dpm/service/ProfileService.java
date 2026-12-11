package com.example.dpm.service;

import com.example.dpm.common.BusinessException;
import com.example.dpm.entity.Profile;
import com.example.dpm.repository.ProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    /** 前台获取个人信息（取第一条记录） */
    public Profile getProfile() {
        List<Profile> all = profileRepository.findAll();
        if (all.isEmpty()) {
            throw new BusinessException("个人信息尚未配置");
        }
        return all.get(0);
    }

    /** 后台保存个人信息（有则更新，无则创建） */
    @Transactional
    public Profile saveProfile(Profile profile) {
        List<Profile> all = profileRepository.findAll();
        if (!all.isEmpty()) {
            profile.setId(all.get(0).getId());
        }
        profile.setUpdatedAt(LocalDateTime.now());
        return profileRepository.save(profile);
    }
}
