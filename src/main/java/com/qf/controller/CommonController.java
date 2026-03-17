package com.qf.controller;

import com.qf.annotation.IgnoreAuth;
import com.qf.service.CommonService;
import com.qf.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
public class CommonController {
    @Autowired
    private CommonService commonService;

    /**
     * 获取table表colunm列表
     * @return
     */
    @IgnoreAuth
    @RequestMapping("/option/{tableName}/{colunmName}")
    public R getOption(@PathVariable("tableName") String tableName,
                       @PathVariable("colunmName") String colunmName,
                       @RequestParam(required = false) String conditionColunm,
                       @RequestParam(required = false) String conditionValue,
                       String level,String parent) {

        HashMap<String, Object> params = new HashMap<>();
        params.put("table", tableName);
        params.put("colunm", colunmName);
        if (StringUtils.isNotBlank(level)){
            params.put("level", level);
        }
        if (StringUtils.isNotBlank(parent)){
            params.put("parent", parent);
        }
        if (StringUtils.isNotBlank(conditionColunm)){
            params.put("conditionColunm", conditionColunm);
        }
        if (StringUtils.isNotBlank(conditionValue)){
            params.put("conditionValue", conditionValue);
        }

        //调用service
        List<String> data = commonService.getOption(params);
        return R.ok().put("data", data);
    }
}
