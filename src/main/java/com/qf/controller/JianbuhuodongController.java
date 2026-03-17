package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.entity.JianbuhuodongEntity;
import com.qf.service.JianbuhuodongService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

@RestController
@RequestMapping("/jianbuhuodong")
public class JianbuhuodongController {

    @Autowired
    private JianbuhuodongService jianbuhuodongService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, JianbuhuodongEntity jianbuhuodong,
                  @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")Date huodongshijianstart,
                  @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")Date huodongshijianend,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<JianbuhuodongEntity> ew = new EntityWrapper<>();
        if(huodongshijianstart!=null) ew.ge("huodongshijian",huodongshijianstart);
        if(huodongshijianend!=null) ew.le("huodongshijian",huodongshijianend);
        //查询结果
        PageUtils pageUtils = jianbuhuodongService.queryPage(params, MPUtil.likeOrEq(ew, jianbuhuodong));
        return R.ok().put("data", pageUtils);

    }


    @RequestMapping("/save")
    public R save(@RequestBody JianbuhuodongEntity jianbuhuodong, HttpServletRequest request) {
        jianbuhuodongService.insert(jianbuhuodong);
        return R.ok().put("data", jianbuhuodong.getId());
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable Long id){
        JianbuhuodongEntity jianbuhuodong = jianbuhuodongService.selectById(id);
        if(jianbuhuodong==null){
            jianbuhuodong.setClicknum(0);
        }
        jianbuhuodong.setClicknum(jianbuhuodong.getClicknum()+1);
        jianbuhuodongService.updateById(jianbuhuodong);
        jianbuhuodong =  jianbuhuodongService.selectView(new EntityWrapper<JianbuhuodongEntity>().eq("id",id));
        return R.ok().put("data", jianbuhuodong);
    }

    @RequestMapping("/update")
    public R update(@RequestBody JianbuhuodongEntity jianbuhuodong){
        jianbuhuodongService.updateById(jianbuhuodong);
        return R.ok();
    }
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jianbuhuodongService.deleteBatchIds(Arrays.asList(ids));
        return  R.ok();

    }

}
