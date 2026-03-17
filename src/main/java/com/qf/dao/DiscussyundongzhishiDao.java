package com.qf.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.entity.view.DiscussyundongzhishiView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DiscussyundongzhishiDao extends BaseMapper<DiscussyundongzhishiEntity> {
    List<DiscussyundongzhishiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyundongzhishiEntity> wrapper);
}
