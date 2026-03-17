package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.YonghuEntity;
import com.qf.utils.PageUtils;

import java.util.Map;

public interface YonghuService extends IService<YonghuEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<YonghuEntity> wrapper);
}
