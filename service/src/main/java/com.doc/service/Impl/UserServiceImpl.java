package com.doc.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import com.doc.entity.dto.LoginDTO;
import com.doc.entity.pojo.User;
import com.doc.mapper.UserMapper;
import com.doc.result.Result;
import com.doc.result.UserHolder;
import com.doc.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;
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
    public Result login(LoginDTO loginDTO) throws Exception {

        log.info("login要处理的数据username为{}，password为{}", loginDTO.getUsername(), loginDTO.getPassword());
        User user = userMapper.queryOne(loginDTO.getUsername());
        log.info("用户信息为{}", user);
        //1.检测是否有用户
        if (user == null) {
            log.info("用户不存在");
            // TODO: 2025/10/29 异常需要自定义
            throw new Exception("用户不存在");
        }
        //密码是否正确
        if (!user.getPassword().equals(loginDTO.getPassword())) {
            log.info("密码错误");
            // TODO: 2025/10/29 异常需要自定义
            throw new Exception("密码错误");
        }
        //转map，放hash
        User threadUser = new User();
        BeanUtils.copyProperties(user, threadUser);
        UserHolder.saveUser(threadUser);
        user.setPassword("******");
        String key = UUID.randomUUID().toString();
        Map<String, Object> userMap = BeanUtil.beanToMap(user, new HashMap<>(),
                CopyOptions.create()
                        .setIgnoreNullValue(true)
                        .setFieldValueEditor((fieldName, fieldValue) -> fieldValue.toString()));
        stringRedisTemplate.opsForHash().putAll(LOGIN_TOKEN+key, userMap);
        stringRedisTemplate.expire(LOGIN_TOKEN+key, COMMON_TTL, TimeUnit.MINUTES);


        return Result.success(key);
    }
}
