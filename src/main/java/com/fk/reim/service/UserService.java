package com.fk.reim.service;

import com.fk.reim.dto.LoginDTO;
import com.fk.reim.vo.LoginVO;

public interface UserService {

    LoginVO login(LoginDTO dto);
}
