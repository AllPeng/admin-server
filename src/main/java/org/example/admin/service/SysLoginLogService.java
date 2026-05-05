package org.example.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.admin.entity.SysLoginLog;

public interface SysLoginLogService extends IService<SysLoginLog> {

    void recordLogin(Long userId, String username, String loginType, String ip, String userAgent);

    void recordLogout(String username);
}
