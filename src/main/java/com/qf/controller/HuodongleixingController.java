package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.SysLog;
import com.qf.entity.HuodongleixingEntity;
import com.qf.service.HuodongleixingService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/huodongleixing")
public class HuodongleixingController {

    @Autowired
    private HuodongleixingService huodongleixingService;

    /**
     * 后台列表
     *
     * @param map
     * @param huodongleixingEntity
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> map, HuodongleixingEntity huodongleixingEntity) {
        //设置查询条件
        EntityWrapper<HuodongleixingEntity> ew = new EntityWrapper<>();
        //查询结果
        PageUtils page = huodongleixingService.queryPage(map, MPUtil.likeOrEq(ew, huodongleixingEntity));
        return R.ok().put("data", page);
    }

    @RequestMapping("/save")
    @SysLog("添加活动类型")
    public R save(@RequestBody HuodongleixingEntity huodongleixing) {
        //验证字段唯一性
        if(huodongleixingService.selectCount(new EntityWrapper<HuodongleixingEntity>().eq("huodongleixing", huodongleixing.getHuodongleixing())) > 0) {
            return R.error("活动类型已存在");
        }
        huodongleixingService.insert(huodongleixing);
        return R.ok().put("data", huodongleixing);
    }

    /**
     * 后台详情
     * @param id
     * @return
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable Long id){
        HuodongleixingEntity huodongleixing = huodongleixingService.selectById(id);
        return R.ok().put("data", huodongleixing);
    }

    @RequestMapping("/update")
    @SysLog("活动类型修改")
    @Transactional
    public R update(@RequestBody HuodongleixingEntity huodongleixing){
        if(huodongleixingService.selectCount(new EntityWrapper<HuodongleixingEntity>().ne("id",huodongleixing.getId()).eq("huodongleixing",huodongleixing.getHuodongleixing())) > 0) {
            return R.error("活动类型已存在");
        }
        //更新活动类型
        huodongleixingService.updateById(huodongleixing);
        return R.ok();
    }
    @RequestMapping("/delete")
    @SysLog("活动类型删除")
    public R delete(@RequestBody Long[] ids){
        huodongleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();

    }
}
