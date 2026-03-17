package com.qf.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.qf.entity.YonghuEntity;
import com.qf.entity.YundongzhishiEntity;
import com.qf.entity.view.YundongzhishiView;
import com.qf.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

public interface YundongzhishiService extends IService<YundongzhishiEntity> {
    PageUtils queryPage(Map<String, Object> params, Wrapper<YundongzhishiEntity> wrapper);

    YundongzhishiView selectView(@Param("ew") Wrapper<YundongzhishiEntity> wrapper);
}
