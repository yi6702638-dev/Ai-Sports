package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.YunDongzhishiDao;
import com.qf.entity.YundongzhishiEntity;
import com.qf.entity.view.YundongzhishiView;
import com.qf.service.YundongzhishiService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("yundongzhishiService")
public class YundongzhishiServiceImpl extends ServiceImpl<YunDongzhishiDao, YundongzhishiEntity>implements YundongzhishiService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongzhishiEntity> wrapper) {
        Page<YundongzhishiView> page = new Query<YundongzhishiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }

    @Override
    public YundongzhishiView selectView(Wrapper<YundongzhishiEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }
}
