package com.qf.service.impl;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.qf.dao.DiscussyundongzhishiDao;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.entity.view.DiscussyundongzhishiView;
import com.qf.service.DiscussyundongzhishiService;
import com.qf.utils.PageUtils;
import com.qf.utils.Query;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("discussyundongzhishiService")
public class DiscussyundongzhishiServiceImpl extends ServiceImpl<DiscussyundongzhishiDao, DiscussyundongzhishiEntity> implements DiscussyundongzhishiService {
    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyundongzhishiEntity> wrapper) {
        Page<DiscussyundongzhishiView> page = new Query<DiscussyundongzhishiView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
        PageUtils pageUtils = new PageUtils(page);
        return pageUtils;
    }
}
