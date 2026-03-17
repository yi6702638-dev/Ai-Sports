package com.qf.entity.vo;

import java.io.Serializable;


/**
 * 知识类别
 * @author 
 * @email 
 * @date 2025-03-19 22:48:36
 */
public class ZhishileibieVO implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 图片
	 */
	
	private String image;
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setImage(String image) {
		this.image = image;
	}
	
	/**
	 * 获取：图片
	 */
	public String getImage() {
		return image;
	}
			
}
