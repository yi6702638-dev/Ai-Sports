package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.HuodongbaomingDao;
import com.qf.entity.HuodongbaomingEntity;
import com.qf.entity.view.HuodongbaomingView;
import com.qf.service.HuodongbaomingService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("huodongbaomingService")
public class HuodongbaomingServiceImpl extends ServiceImpl<HuodongbaomingDao, HuodongbaomingEntity>implements HuodongbaomingService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<HuodongbaomingEntity> wrapper) {
        Page<HuodongbaomingView> page = new Query<HuodongbaomingView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
