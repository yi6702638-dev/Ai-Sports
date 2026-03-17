package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.HuodongleixingEntity;
import com.qf.entity.JianbuhuodongEntity;
import com.qf.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.Map;


public interface JianbuhuodongService extends IService<JianbuhuodongEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<JianbuhuodongEntity> wrapper);

    JianbuhuodongEntity selectView(@Param("ew") Wrapper<JianbuhuodongEntity> id);
}
