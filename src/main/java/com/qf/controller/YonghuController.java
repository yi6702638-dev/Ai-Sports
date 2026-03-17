package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.SysLog;
import com.qf.entity.TokenEntity;
import com.qf.entity.YonghuEntity;
import com.qf.service.TokenService;
import com.qf.service.YonghuService;
import com.qf.utils.DeSensUtil;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yonghu")
public class YonghuController {
    @Autowired
    private YonghuService yonghuService;
    @Autowired
    private TokenService tokenService;

    /**
     * 数据列表
     *
     * @param params
     * @param yonghu
     * @param request
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, YonghuEntity yonghu,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<YonghuEntity> ew = new EntityWrapper<>();
        //查询结果
        PageUtils page = yonghuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghu), params), params));
        HashMap<String, String> deSens = new HashMap<>();
        //给需要脱敏字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }

    @RequestMapping("/save")
    @SysLog("新增用户")
    public R save(@RequestBody YonghuEntity yonghu, HttpServletRequest request) {
        //验证字段唯一性 否则返回错误信息
        if (yonghuService.selectCount(new EntityWrapper<YonghuEntity>().eq("yonghuzhanghao", yonghu.getYonghuzhanghao())) > 0) {
            return R.error("用户账号已存在");
        }
        YonghuEntity u = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuzhanghao", yonghu.getYonghuzhanghao()));
        if (u != null) {
            return R.error("用户已存在");
        }
//        yonghu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
        yonghu.setId(new Date().getTime());
        yonghuService.insert(yonghu);
        return R.ok().put("data", yonghu.getId());
    }

    @RequestMapping("/delete")
    @SysLog("删除用户")
    public R delete(@RequestBody Long[] ids, HttpServletRequest request) {
        yonghuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();

    }

    /**
     * 后台修改详情
     *
     * @param id
     * @return
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        YonghuEntity yonghuEntity = yonghuService.selectById(id);
        HashMap<String, String> deSens = new HashMap<>();
        //脱敏
        DeSensUtil.desensitize(yonghuEntity, deSens);
        return R.ok().put("data", yonghuEntity);
    }

    @RequestMapping("/update")
    @Transactional
    @SysLog("修改用户提交")
    public R update(@RequestBody YonghuEntity yonghu, HttpServletRequest request) {
        if (yonghuService.selectCount(new EntityWrapper<YonghuEntity>().ne("id", yonghu.getId()).eq("yonghuzhanghao", yonghu.getYonghuzhanghao())) > 0) {
            return R.error("用户账号已存在");
        }
        yonghuService.updateById(yonghu);
        if (null != yonghu.getYonghuzhanghao()) {
            //修改 token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(yonghu.getYonghuzhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", yonghu.getId()));

        }
        return R.ok();
    }
}
