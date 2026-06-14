package com.aicompanion.user.service;

import com.aicompanion.user.dto.LoginDTO;
import com.aicompanion.user.dto.RegisterDTO;
import com.aicompanion.user.dto.UserDTO;
import com.aicompanion.user.vo.LoginVO;
import com.aicompanion.user.vo.UserVO;

public interface UserService {

    void register(RegisterDTO registerDTO);

    LoginVO login(LoginDTO loginDTO);

    UserVO getUserInfo(Long id);

    void updateUser(Long id, UserDTO userDTO);
}
