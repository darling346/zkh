package com.fk.reim.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("fk_user")
public class User {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String empNo;

    private String name;

    private String role;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
