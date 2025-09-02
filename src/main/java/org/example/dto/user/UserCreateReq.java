package org.example.dto.user;

import lombok.Data;

@Data
public class UserCreateReq {
    private String jobNumber;
    private String phoneNumber;
    private String password;
    private String name;
    private String roleName; // admin/user/device
}
