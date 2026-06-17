package com.fk.reim.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fk.reim.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
