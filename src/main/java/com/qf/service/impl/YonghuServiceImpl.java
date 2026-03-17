package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.YonghuDao;
import com.qf.entity.YonghuEntity;
import com.qf.entity.view.YonghuView;
import com.qf.service.YonghuService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("yonghuService")
public class YonghuServiceImpl extends ServiceImpl<YonghuDao, YonghuEntity>implements YonghuService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<YonghuEntity> wrapper) {
        Page<YonghuView> page = new Query<YonghuView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
