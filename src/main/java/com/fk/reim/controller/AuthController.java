package com.fk.reim.controller;

import com.fk.reim.common.result.Result;
import com.fk.reim.dto.LoginDTO;
import com.fk.reim.service.UserService;
import com.fk.reim.vo.LoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody @Valid LoginDTO dto) {
        return Result.ok(userService.login(dto));
    }
}
