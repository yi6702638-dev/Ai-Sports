package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.entity.YundongjihuaEntity;
import com.qf.service.YundongjihuaService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/yundongjihua")
public class YundongjihuaController {
    @Autowired
    private YundongjihuaService yundongjihuaService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, YundongjihuaEntity yundongjihua,
                  HttpServletRequest request, HttpServletResponse response) {
        EntityWrapper<YundongjihuaEntity> ew = new EntityWrapper<>();
        PageUtils pageUtils = yundongjihuaService.queryPage(params, MPUtil.sort(MPUtil.likeOrEq(ew, yundongjihua), params));
        return R.ok().put("data", pageUtils);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable Long id){
        YundongjihuaEntity yundongjihua = yundongjihuaService.selectById(id);
        return R.ok().put("data", yundongjihua);
    }

    @RequestMapping("/update")
    public R update(@RequestBody YundongjihuaEntity yundongjihua){
        yundongjihuaService.updateById(yundongjihua);
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yundongjihuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

}
