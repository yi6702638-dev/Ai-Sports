package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.HuodongleixingEntity;
import com.qf.entity.StoreupEntity;
import com.qf.utils.PageUtils;

import java.util.Map;


public interface HuodongleixingService extends IService<HuodongleixingEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<HuodongleixingEntity> wrapper);
}
