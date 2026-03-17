package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.ZhiShileiieDao;
import com.qf.entity.ZhishileibieEntity;
import com.qf.entity.view.ZhishileibieView;
import com.qf.service.ZhishileibieService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("zhishileibieService")
public class ZhishileibieServiceImpl extends ServiceImpl<ZhiShileiieDao, ZhishileibieEntity> implements ZhishileibieService {

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhishileibieEntity> wrapper) {
        Page<ZhishileibieView> page = new Query<ZhishileibieView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
