package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.JianbuhuodongDao;
import com.qf.entity.JianbuhuodongEntity;
import com.qf.entity.view.JianbuhuodongView;
import com.qf.service.JianbuhuodongService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("jianbuhuodongService")
public class JianbuhuodongServiceImpl extends ServiceImpl<JianbuhuodongDao, JianbuhuodongEntity>implements JianbuhuodongService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<JianbuhuodongEntity> wrapper) {
        Page<JianbuhuodongView> page = new Query<JianbuhuodongView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }

    @Override
    public JianbuhuodongEntity selectView(Wrapper<JianbuhuodongEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }
}
