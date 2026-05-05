package org.example.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.admin.entity.SysLoginLog;
import org.example.admin.mapper.SysLoginLogMapper;
import org.example.admin.service.SysLoginLogService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SysLoginLogServiceImpl extends ServiceImpl<SysLoginLogMapper, SysLoginLog> implements SysLoginLogService {

    @Override
    public void recordLogin(Long userId, String username, String loginType, String ip, String userAgent) {
        SysLoginLog log = new SysLoginLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setLoginType(loginType);
        log.setIp(ip);
        log.setUserAgent(userAgent);
        log.setStatus(1);
        log.setCreateTime(LocalDateTime.now());
        save(log);
    }

    @Override
    public void recordLogout(String username) {
        SysLoginLog log = new SysLoginLog();
        log.setUsername(username);
        log.setLoginType("-");
        log.setStatus(0);
        log.setCreateTime(LocalDateTime.now());
        save(log);
    }
}
