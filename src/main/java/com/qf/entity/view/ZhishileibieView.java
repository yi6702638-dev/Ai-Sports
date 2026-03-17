package com.qf.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;

import com.qf.entity.ZhishileibieEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 知识类别
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-03-19 22:48:36
 */
@TableName("zhishileibie")
public class ZhishileibieView extends ZhishileibieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhishileibieView(){
	}
 
 	public ZhishileibieView(ZhishileibieEntity zhishileibieEntity){
 	try {
			BeanUtils.copyProperties(this, zhishileibieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
