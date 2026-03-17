package com.qf.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.qf.entity.JianbuhuodongEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 健步活动
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-03-19 22:48:37
 */
@TableName("jianbuhuodong")
public class JianbuhuodongView extends JianbuhuodongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JianbuhuodongView(){
	}
 
 	public JianbuhuodongView(JianbuhuodongEntity jianbuhuodongEntity){
 	try {
			BeanUtils.copyProperties(this, jianbuhuodongEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
