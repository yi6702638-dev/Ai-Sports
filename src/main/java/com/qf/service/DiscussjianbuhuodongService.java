package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.DiscussjianbuhuodongEntity;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.utils.PageUtils;

import java.util.Map;

public interface DiscussjianbuhuodongService extends IService<DiscussjianbuhuodongEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjianbuhuodongEntity> wrapper);
}
