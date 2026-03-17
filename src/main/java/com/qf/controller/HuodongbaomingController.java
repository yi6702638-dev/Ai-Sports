package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.entity.HuodongbaomingEntity;
import com.qf.entity.HuodongleixingEntity;
import com.qf.service.HuodongbaomingService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/huodongbaoming")
public class HuodongbaomingController {
    @Autowired
    private HuodongbaomingService huodongbaomingService;

    /**
     * 后台列表
     * @param params
     * @param huodongbaoming
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String,Object> params, HuodongbaomingEntity huodongbaoming,
                  HttpServletRequest request){
        //获取表名
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("yonghu")){
            huodongbaoming.setYonghuzhanghao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<HuodongbaomingEntity> ew = new EntityWrapper<>();
        //查询结果
        PageUtils pageUtils = huodongbaomingService.queryPage(params, MPUtil.sort(MPUtil.likeOrEq(ew, huodongbaoming), params));
        return R.ok().put("data",pageUtils);

    }

    /**
     * 后台详情
     * @return
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable Long id){
        HuodongbaomingEntity huodongbaoming = huodongbaomingService.selectById(id);
        return R.ok().put("data", huodongbaoming);
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huodongbaomingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids,@RequestParam String sfsh,@RequestParam String shhf){
        ArrayList<HuodongbaomingEntity> list = new ArrayList<>();
        for (Long id : ids) {
            HuodongbaomingEntity huodongbaoming = huodongbaomingService.selectById(id);
            huodongbaoming.setSfsh(sfsh);
            huodongbaoming.setShhf(shhf);
            list.add(huodongbaoming);
        }
        huodongbaomingService.updateBatchById(list);
        return R.ok();
    }


}
