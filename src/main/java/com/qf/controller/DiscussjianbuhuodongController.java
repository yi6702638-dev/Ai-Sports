package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.entity.DiscussjianbuhuodongEntity;
import com.qf.service.DiscussjianbuhuodongService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/discussjianbuhuodong")
public class DiscussjianbuhuodongController {
    @Autowired
    private DiscussjianbuhuodongService discussjianbuhuodongService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscussjianbuhuodongEntity discussjianbuhuodong) {
        //设置查询条件
        EntityWrapper<DiscussjianbuhuodongEntity> ew = new EntityWrapper<>();
        //查询结果
        PageUtils pageUtils = discussjianbuhuodongService.queryPage(params, MPUtil.sort(MPUtil.likeOrEq(ew, discussjianbuhuodong), params));
        return R.ok().put("data",pageUtils);

    }
}
