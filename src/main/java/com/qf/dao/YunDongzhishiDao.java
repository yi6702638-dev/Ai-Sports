package com.qf.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.qf.entity.YundongzhishiEntity;
import com.qf.entity.view.YundongzhishiView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface YunDongzhishiDao extends BaseMapper<YundongzhishiEntity> {
    public List<YundongzhishiView> selectListView(Pagination page,@Param("ew") Wrapper<YundongzhishiEntity> wrapper);

    YundongzhishiView selectView(@Param("ew") Wrapper<YundongzhishiEntity> wrapper);
}
