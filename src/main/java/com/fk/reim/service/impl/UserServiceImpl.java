package com.fk.reim.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fk.reim.common.exception.BusinessException;
import com.fk.reim.common.security.JwtUtil;
import com.fk.reim.dto.LoginDTO;
import com.fk.reim.entity.User;
import com.fk.reim.mapper.UserMapper;
import com.fk.reim.service.UserService;
import com.fk.reim.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getEmpNo, dto.getEmpNo())
                        .eq(User::getName, dto.getName())
        );

        if (user == null) {
            throw new BusinessException(401, "工号或姓名不正确");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getEmpNo(), user.getName(), user.getRole());

        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setUserId(user.getId());
        vo.setEmpNo(user.getEmpNo());
        vo.setName(user.getName());
        vo.setRole(user.getRole());

        log.info("用户[{}]登录成功，角色: {}", user.getEmpNo(), user.getRole());
        return vo;
    }
}
