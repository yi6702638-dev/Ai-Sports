package com.qf.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.qf.entity.ZhishileibieEntity;
import com.qf.entity.view.ZhishileibieView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ZhiShileiieDao extends BaseMapper<ZhishileibieEntity> {

    List<ZhishileibieView> selectListView(Pagination page, @Param("ew") Wrapper<ZhishileibieEntity> wrapper);
}
