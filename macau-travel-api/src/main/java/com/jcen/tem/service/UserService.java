package com.jcen.tem.service;

import cn.hutool.crypto.digest.DigestUtil;
import com.jcen.tem.document.UserDocument;
import com.jcen.tem.dto.LoginRequest;
import com.jcen.tem.dto.RegisterRequest;
import com.jcen.tem.repository.UserRepository;
import com.jcen.tem.vo.AttractionVO;
import com.jcen.tem.vo.WeatherVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

@Slf4j
@Service
public class UserService {

    @Resource
    private UserRepository userRepository;

    @Resource
    private WeatherService weatherService;

    @Resource
    private AttractionService attractionService;

    public String login(LoginRequest request) {
        UserDocument user = userRepository.findByUsername(request.getUsername());

        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        String encryptedPassword = DigestUtil.md5Hex(request.getPassword());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        return user.getId();
    }

    public String register(RegisterRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("两次密码不一致");
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }

        UserDocument user = new UserDocument();
        user.setUsername(request.getUsername());
        user.setPassword(DigestUtil.md5Hex(request.getPassword()));
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        user.setEmail(request.getEmail());
        user.setRole("user");
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());

        user = userRepository.save(user);
        return user.getId();
    }

    public UserDocument getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public WeatherVO getUserRecommendations(String userId) {
        return weatherService.getTravelAdvice("澳门");
    }

    public boolean updateUser(String userId, UserDocument user) {
        UserDocument existing = userRepository.findById(userId).orElse(null);
        if (existing == null) {
            return false;
        }

        if (user.getNickname() != null) {
            existing.setNickname(user.getNickname());
        }
        if (user.getEmail() != null) {
            existing.setEmail(user.getEmail());
        }
        if (user.getPhone() != null) {
            existing.setPhone(user.getPhone());
        }
        if (user.getAvatar() != null) {
            existing.setAvatar(user.getAvatar());
        }
        if (user.getInterestCategories() != null) {
            existing.setInterestCategories(user.getInterestCategories());
        }
        if (user.getInterestTags() != null) {
            existing.setInterestTags(user.getInterestTags());
        }
        if (user.getBudgetPreference() != null) {
            existing.setBudgetPreference(user.getBudgetPreference());
        }

        existing.setUpdateTime(new Date());
        userRepository.save(existing);
        return true;
    }

    public boolean updatePreferences(String userId, com.jcen.tem.dto.UserPreferenceRequest request) {
        UserDocument existing = userRepository.findById(userId).orElse(null);
        if (existing == null) {
            return false;
        }

        if (request.getCategories() != null) {
            existing.setInterestCategories(request.getCategories());
        }
        if (request.getTags() != null) {
            existing.setInterestTags(request.getTags());
        }
        if (request.getBudgetPreference() != null) {
            existing.setBudgetPreference(request.getBudgetPreference());
        }

        existing.setUpdateTime(new Date());
        userRepository.save(existing);
        return true;
    }

    /**
     * 修改用户密码
     */
    public boolean changePassword(String userId, String oldPassword, String newPassword) {
        UserDocument existing = userRepository.findById(userId).orElse(null);
        if (existing == null) {
            throw new RuntimeException("用户不存在");
        }

        // 验证旧密码
        String hashedOldPassword = DigestUtil.md5Hex(oldPassword);
        if (!hashedOldPassword.equals(existing.getPassword())) {
            throw new RuntimeException("原密码错误");
        }

        // 更新为新密码
        String hashedNewPassword = DigestUtil.md5Hex(newPassword);
        existing.setPassword(hashedNewPassword);
        existing.setUpdateTime(new Date());
        userRepository.save(existing);
        
        log.info("用户 {} 密码修改成功", userId);
        return true;
    }

    /**
     * 更新用户头像
     */
    public boolean updateAvatar(String userId, String avatarUrl) {
        UserDocument existing = userRepository.findById(userId).orElse(null);
        if (existing == null) {
            throw new RuntimeException("用户不存在");
        }

        existing.setAvatar(avatarUrl);
        existing.setUpdateTime(new Date());
        userRepository.save(existing);
        
        log.info("用户 {} 头像更新成功: {}", userId, avatarUrl);
        return true;
    }
}
