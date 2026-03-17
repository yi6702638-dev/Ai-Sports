package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.entity.HuodongbaomingEntity;
import com.qf.utils.PageUtils;

import java.util.Map;

public interface HuodongbaomingService extends IService<HuodongbaomingEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<HuodongbaomingEntity> wrapper);
}
