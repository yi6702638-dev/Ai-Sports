package com.qf.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.qf.entity.DiscussjianbuhuodongEntity;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.entity.view.DiscussjianbuhuodongView;
import com.qf.entity.view.DiscussyundongzhishiView;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import javax.xml.ws.soap.MTOM;
import java.util.List;
@Mapper
public interface DiscussjianbuhuodongDao extends BaseMapper<DiscussjianbuhuodongEntity> {
    List<DiscussjianbuhuodongView> selectListView(Pagination page, @Param("ew") Wrapper<DiscussjianbuhuodongEntity> wrapper);
}
