package com.qf.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;

import com.qf.entity.DiscussyundongzhishiEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
 * 运动知识评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-03-19 22:48:39
 */
@TableName("discussyundongzhishi")
public class DiscussyundongzhishiView extends DiscussyundongzhishiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussyundongzhishiView(){
	}
 
 	public DiscussyundongzhishiView(DiscussyundongzhishiEntity discussyundongzhishiEntity){
 	try {
			BeanUtils.copyProperties(this, discussyundongzhishiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
