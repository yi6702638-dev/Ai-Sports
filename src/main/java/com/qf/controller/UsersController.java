package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.qf.annotation.IgnoreAuth;
import com.qf.entity.UsersEntity;
import com.qf.service.TokenService;
import com.qf.service.UsersService;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

@RequestMapping("users")
@RestController
public class UsersController {
    @Autowired
    private UsersService usersService;
    @Autowired
    TokenService tokenService;

    /**
     * 登录
     * @param username
     * @param password
     * @param captcha
     * @param request
     * @return
     */
    @IgnoreAuth
    @RequestMapping("/login")
    public R login(String username, String password, String captcha, HttpServletRequest request) {
        UsersEntity user = usersService.selectOne(new EntityWrapper<UsersEntity>().eq("username", username));
        if(user==null || !user.getPassword().equals(password)){
            return R.error("账号或者密码不正确");
        }
        String token = tokenService.generateToken(user.getId(), username, "users", user.getRole());
        return R.ok().put("token", token);

    }

    @RequestMapping("/session")
    public R getCurrentUser(HttpServletRequest request) {
        Long userId = (Long)request.getSession().getAttribute("userId");
        UsersEntity user = usersService.selectById(userId);
        return R.ok().put("data", user);
    }


}
