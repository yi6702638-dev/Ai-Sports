package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.entity.DiscussyundongzhishiEntity;
import com.qf.service.DiscussyundongzhishiService;
import com.qf.utils.MPUtil;
import com.qf.utils.PageUtils;
import com.qf.utils.R;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * 运动知识评论表
 */
@RestController
@RequestMapping("/discussyundongzhishi")
public class DiscussyundongzhishiController {

    @Autowired
    private DiscussyundongzhishiService discussyundongzhishiService;

    /**
     * 查询运动知识评论列表
     *
     * @param params
     * @param discussyundongzhishi
     * @param request
     * @return
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, DiscussyundongzhishiEntity discussyundongzhishi,
                  HttpServletRequest request) {

        // 设置查询条件
        EntityWrapper<DiscussyundongzhishiEntity> ew = new EntityWrapper<>();
        //查询结果
        PageUtils page = discussyundongzhishiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussyundongzhishi), params), params));
        return R.ok().put("data", page);
    }
}
