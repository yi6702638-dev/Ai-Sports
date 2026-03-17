package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.YonghuEntity;
import com.qf.entity.YundongjihuaEntity;
import com.qf.utils.PageUtils;

import java.util.Map;

public interface YundongjihuaService extends IService<YundongjihuaEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<YundongjihuaEntity> wrapper);
}
