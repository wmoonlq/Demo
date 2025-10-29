package com.doc.service.Impl;

import com.doc.entity.dto.LoginDTO;
import com.doc.entity.pojo.User;
import com.doc.mapper.UserMapper;
import com.doc.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static com.doc.util.RedisConstants.COMMON_TTL;
import static com.doc.util.RedisConstants.LOGIN_TOKEN;

@Service
@Slf4j
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    UserMapper userMapper;
    StringRedisTemplate stringRedisTemplate;

    @Override
    public String login(LoginDTO loginDTO) throws Exception {
        log.info("login要处理的数据username为{}，password为{}", loginDTO.getUsername(), loginDTO.getPassword());
        User user = userMapper.queryOne(loginDTO.getUsername());
        log.info("用户信息为{}", user);
        //1.检测是否有用户
        if (user == null) {
            log.info("用户不存在");
            throw new Exception("用户不存在");
        }
        if (!user.getPassword().equals(loginDTO.getPassword())) {
            log.info("密码错误");
            throw new Exception("密码错误");
        }
        String result = user.getName().hashCode() + "";
        stringRedisTemplate.opsForValue().set(LOGIN_TOKEN+user.getId(), result, COMMON_TTL, TimeUnit.SECONDS);

        return result;
    }
}
