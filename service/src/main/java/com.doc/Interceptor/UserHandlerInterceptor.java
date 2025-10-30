package com.doc.Interceptor;

import cn.hutool.core.bean.BeanUtil;
import com.doc.entity.pojo.User;
import com.doc.result.UserHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.Map;

import static com.doc.util.RedisConstants.LOGIN_TOKEN;

@Component
@Slf4j
public class UserHandlerInterceptor implements HandlerInterceptor {
    @Autowired
    StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //请求头里拿数据
        String token = request.getHeader("authorization");
        log.info("拦截到token为{}", token);
        //判断redis有没有

        Map<Object, Object> userMap = stringRedisTemplate.opsForHash().entries(LOGIN_TOKEN+token);
        // 3.判断用户是否存在
        if (userMap.isEmpty()) {
            return false;
        }
        // 5.将查询到的hash数据转为UserDTO
        User user = BeanUtil.fillBeanWithMap(userMap, new User(), false);
        log.info("Redis中用户信息为{}", user);
        UserHolder.saveUser(user);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserHolder.removeUser();
    }
}
