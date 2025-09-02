package org.example.dto.user;

import lombok.Data;

@Data
public class UserLoginReq {
    private String login;   // 支持工号或手机号
    private String password;
}
