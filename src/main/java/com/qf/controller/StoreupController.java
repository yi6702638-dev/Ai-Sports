package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.IgnoreAuth;
import com.qf.annotation.SysLog;
import com.qf.entity.StoreupEntity;
import com.qf.service.StoreupService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/storeup")
public class StoreupController {
    @Autowired
    private StoreupService storeupService;

    /**
     * 前台列表
     * @param params
     * @param storeup
     * @param request
     * @return
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, StoreupEntity storeup,
                  HttpServletRequest request){

        EntityWrapper<StoreupEntity> ew = new EntityWrapper<>();
        PageUtils page =  storeupService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew,storeup),params),params));
       return R.ok().put("data", page);
    }

    @RequestMapping("/delete")
    @SysLog("/删除收藏表")
    public R delete(@RequestBody Long[] ids ){
        storeupService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}
