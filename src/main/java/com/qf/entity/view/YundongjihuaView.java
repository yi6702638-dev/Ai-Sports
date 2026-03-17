package com.qf.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.qf.entity.YundongjihuaEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 运动计划
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-03-19 22:48:37
 */
@TableName("yundongjihua")
public class YundongjihuaView extends YundongjihuaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YundongjihuaView(){
	}
 
 	public YundongjihuaView(YundongjihuaEntity yundongjihuaEntity){
 	try {
			BeanUtils.copyProperties(this, yundongjihuaEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
