package org.example.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.admin.common.BusinessException;
import org.example.admin.common.RedisUtils;
import org.example.admin.dto.LoginDTO;
import org.example.admin.dto.LoginVO;
import org.example.admin.dto.RegisterDTO;
import org.example.admin.entity.SysUser;
import org.example.admin.mapper.SysUserMapper;
import org.example.admin.security.JwtUtils;
import org.example.admin.service.SysLoginLogService;
import org.example.admin.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private SysLoginLogService loginLogService;

    @Override
    public LoginVO login(LoginDTO dto, String loginType, String ip, String userAgent) {
        SysUser user = getByUsername(dto.getUsername());
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        String token = jwtUtils.generateToken(user.getId(), user.getUsername());
        redisUtils.set("token:" + user.getUsername(), token, 2, TimeUnit.HOURS);
        loginLogService.recordLogin(user.getId(), user.getUsername(), loginType, ip, userAgent);
        return new LoginVO(token, user.getId(), user.getUsername());
    }

    @Override
    public void logout(String username) {
        redisUtils.delete("token:" + username);
        loginLogService.recordLogout(username);
    }

    @Override
    public void register(RegisterDTO dto) {
        SysUser exist = getByUsername(dto.getUsername());
        if (exist != null) {
            throw new BusinessException("用户名已存在");
        }
        SysUser user = new SysUser();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setStatus(1);
        save(user);
    }

    @Override
    public SysUser getByUsername(String username) {
        return getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
    }
}
