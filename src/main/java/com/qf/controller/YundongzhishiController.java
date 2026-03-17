package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.SysLog;
import com.qf.entity.YundongzhishiEntity;
import com.qf.service.YundongzhishiService;
import com.qf.utils.DeSensUtil;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yundongzhishi")
public class YundongzhishiController {


    @Autowired
    private YundongzhishiService yundongzhishiService;

    /**
     * 后台运动知识列表
     *
     * @param
     * @param yundongzhishi
     * @param request
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, YundongzhishiEntity yundongzhishi,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<YundongzhishiEntity> ew = new EntityWrapper<YundongzhishiEntity>();
        //查询
        PageUtils page = yundongzhishiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongzhishi), params), params));
        //脱敏
        HashMap<String, String> deSens = new HashMap<>();
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }

    @RequestMapping("/save")
    @SysLog("新增运动知识")
    public R save(@RequestBody YundongzhishiEntity yundongzhishi, HttpServletRequest request) {
        yundongzhishiService.insert(yundongzhishi);
        return R.ok().put("data", yundongzhishi.getId());
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        YundongzhishiEntity yundongzhishi = yundongzhishiService.selectById(id);
        if (null == yundongzhishi.getClicknum()) {
            yundongzhishi.setClicknum(0);
        }
        yundongzhishi.setClicknum(yundongzhishi.getClicknum() + 1);
        yundongzhishiService.updateById(yundongzhishi);
        yundongzhishi = yundongzhishiService.selectView(new EntityWrapper<YundongzhishiEntity>().eq("id", id));
        return R.ok().put("data", yundongzhishi);
    }

    @RequestMapping("/delete")
    @SysLog("删除运动知识")
    public R delete(@RequestBody Long[] ids) {
        yundongzhishiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();

    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改运动知识")
    public R update(@RequestBody YundongzhishiEntity yundongzhishi) {
        yundongzhishiService.updateById(yundongzhishi);
        return R.ok();
    }

}
