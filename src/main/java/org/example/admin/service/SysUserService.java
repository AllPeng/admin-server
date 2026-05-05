package org.example.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.admin.dto.LoginDTO;
import org.example.admin.dto.LoginVO;
import org.example.admin.dto.RegisterDTO;
import org.example.admin.entity.SysUser;

public interface SysUserService extends IService<SysUser> {

    LoginVO login(LoginDTO dto, String loginType, String ip, String userAgent);

    void register(RegisterDTO dto);

    SysUser getByUsername(String username);

    void logout(String username);
}
