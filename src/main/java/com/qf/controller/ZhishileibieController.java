package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.SysLog;
import com.qf.entity.ZhishileibieEntity;
import com.qf.service.ZhishileibieService;
import com.qf.utils.DeSensUtil;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/zhishileibie")
public class ZhishileibieController {
    @Autowired
    private ZhishileibieService zhishileibieService;

    /**
     * 后台列表
     *
     * @param params
     * @param zhishileibie
     * @param request
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, ZhishileibieEntity zhishileibie,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<ZhishileibieEntity> ew = new EntityWrapper<ZhishileibieEntity>();
        //查询结果
        PageUtils page = zhishileibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhishileibie), params), params));
        //脱敏
        HashMap<String, String> deSens = new HashMap<>();
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    @RequestMapping("/save")
    @SysLog("新增知识类别")
    public R save(@RequestBody ZhishileibieEntity zhishileibie, HttpServletRequest request) {
        //验证字段唯一性
        if(zhishileibieService.selectCount(new EntityWrapper<ZhishileibieEntity>().eq("zhishileibie", zhishileibie.getZhishileibie())) > 0){
            return R.error("只是类别已存在");
        }
        zhishileibieService.insert(zhishileibie);
        return R.ok().put("data",zhishileibie.getId());
    }

    /**
     * 后台详情
     * @param id
     * @return
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable Long id){
        ZhishileibieEntity zhishileibie = zhishileibieService.selectById(id);
        return R.ok().put("data", zhishileibie);
    }

    @RequestMapping("/delete")
    @SysLog("删除知识类别")
    public R delete(@RequestBody Long[] ids){
        zhishileibieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改知识类别")
    public R update(@RequestBody ZhishileibieEntity zhishileibie,HttpServletRequest request){
        //验证字段唯一性
        if(zhishileibieService.selectCount(new EntityWrapper<ZhishileibieEntity>().ne("id",zhishileibie.getId()).eq("zhishileibie",zhishileibie.getZhishileibie())) > 0){
            return R.error("知识类别已存在");
        }
        //全部更新
        zhishileibieService.updateById(zhishileibie);
        return R.ok();

    }

}
