package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.YundongjihuaDao;
import com.qf.entity.YundongjihuaEntity;
import com.qf.entity.view.YundongjihuaView;
import com.qf.service.YundongjihuaService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("yundongjihuaService")
public class YundongjihuaServiceImpl extends ServiceImpl<YundongjihuaDao, YundongjihuaEntity> implements YundongjihuaService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongjihuaEntity> wrapper) {
        Page<YundongjihuaView> page = new Query<YundongjihuaView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
