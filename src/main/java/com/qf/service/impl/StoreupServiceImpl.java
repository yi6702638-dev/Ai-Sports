package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.StoreupDao;
import com.qf.entity.StoreupEntity;
import com.qf.entity.view.StoreupView;
import com.qf.service.StoreupService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("storeupService")
public class StoreupServiceImpl extends ServiceImpl<StoreupDao, StoreupEntity>implements StoreupService {

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<StoreupEntity> wrapper) {
        Page<StoreupView> page = new Query<StoreupView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
