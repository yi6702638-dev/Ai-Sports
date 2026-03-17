package com.qf.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.qf.annotation.IgnoreAuth;
import com.qf.entity.ConfigEntity;
import com.qf.entity.EiException;
import com.qf.service.ConfigService;
import com.qf.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Date;

@RestController
@RequestMapping("/file")
@SuppressWarnings({"unchecked","rawtypes"})
public class FileController {
    @Autowired
    private ConfigService configService;

    /**
     * 文件上传
     * @param file
     * @param type
     * @return
     */
    @RequestMapping("/upload")
    @IgnoreAuth
    public R upload(@RequestParam("file") MultipartFile file,String type) throws IOException {
        if (file.isEmpty()) {
            throw new EiException("上传文件不能为空");
        }
        String fileExt = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        File path = new File(ResourceUtils.getURL("classpath:static").getPath());
        if(!path.exists()){
            path = new File("");
        }
        File upload = new File(path.getAbsolutePath(), "/upload");
        if (!upload.exists()) {
            upload.mkdirs();
        }
        String filename = new Date().getTime()+"."+ fileExt;
        if (StringUtils.isNotBlank(type) && type.contains("_template")){
            filename = type+"_"+filename;
            new File(upload.getAbsolutePath()+"/"+filename).deleteOnExit();
        }
        File dest =  new File(upload.getAbsolutePath()+"/"+filename);
        file.transferTo(dest);
        if (StringUtils.isNotBlank(type) && type.equals("1")){
            ConfigEntity configEntity = configService.selectOne(new EntityWrapper<ConfigEntity>().eq("name", "faceFile"));
            if (configEntity != null){
                configEntity = new ConfigEntity();
                configEntity.setName("faceFile");
                configEntity.setValue(filename);
            }else {
                configEntity.setValue(filename);
            }
            configService.insertOrUpdate(configEntity);
        }
        return R.ok().put("file",filename);
    }
}
