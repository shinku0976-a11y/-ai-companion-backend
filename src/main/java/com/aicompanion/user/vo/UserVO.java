package com.aicompanion.user.vo;

import com.aicompanion.common.enums.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserVO {

    private Long id;

    private String username;

    private String nickname;

    private String email;

    private String phone;

    private String avatar;

    private UserRole role;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
