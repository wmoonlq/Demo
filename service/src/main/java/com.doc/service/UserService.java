package com.doc.service;

import com.doc.entity.dto.LoginDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;



public interface UserService {


    String login(LoginDTO loginDTO) throws Exception;
}
