package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.DiscussjianbuhuodongDao;
import com.qf.entity.DiscussjianbuhuodongEntity;
import com.qf.entity.view.DiscussjianbuhuodongView;
import com.qf.service.DiscussjianbuhuodongService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("discussjianbuhuodongService")
public class DiscussjianbuhuodongServiceImpl extends ServiceImpl<DiscussjianbuhuodongDao, DiscussjianbuhuodongEntity> implements DiscussjianbuhuodongService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjianbuhuodongEntity> wrapper) {
        Page<DiscussjianbuhuodongView> page = new Query<DiscussjianbuhuodongView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
