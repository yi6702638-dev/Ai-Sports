package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.StoreupEntity;
import com.qf.entity.TokenEntity;
import com.qf.utils.PageUtils;

import java.util.Map;

public interface StoreupService extends IService<StoreupEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<StoreupEntity> wrapper);
}
