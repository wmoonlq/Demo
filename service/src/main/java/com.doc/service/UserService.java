package com.doc.service;

import com.doc.entity.dto.LoginDTO;
import com.doc.result.Result;

import javax.servlet.http.HttpSession;


public interface UserService {


    Result login(LoginDTO loginDTO ) throws Exception;
}
