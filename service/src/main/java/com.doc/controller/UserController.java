package com.doc.controller;

import com.doc.entity.dto.LoginDTO;
import com.doc.result.Result;
import com.doc.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("api")
@Slf4j
@AllArgsConstructor
public class UserController {

    UserService userService;

    @PostMapping("person")
    public String person(HttpServletRequest request) {
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        log.info("name为{}，age为{}", name, age);
        return "success";
    }



    // 登录
    @PostMapping("userLogin")
    public Result userLogin(@RequestBody LoginDTO loginDTO) throws Exception {

        log.info("username为{}，password为{}", loginDTO.getUsername(), loginDTO.getPassword());

        return userService.login(loginDTO);
    }
}
