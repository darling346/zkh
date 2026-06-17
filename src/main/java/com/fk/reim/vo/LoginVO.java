package com.fk.reim.vo;

import lombok.Data;

@Data
public class LoginVO {
    private String token;
    private String userId;
    private String empNo;
    private String name;
    private String role;
}
