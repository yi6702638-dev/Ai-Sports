package com.qf.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;


/**
 * 运动计划
 * @author 
 * @email 
 * @date 2025-03-19 22:48:37
 */
public class YundongjihuaVO implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 计划用时
	 */
	
	private String jihuayongshi;
		
	/**
	 * 打卡次数
	 */
	
	private Integer dakacishu;
		
	/**
	 * 运动目标
	 */
	
	private String yundongmubiao;
		
	/**
	 * 计划详情
	 */
	
	private String jihuaxiangqing;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
		
	/**
	 * 计划时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jihuashijian;
				
	
	/**
	 * 设置：计划用时
	 */
	 
	public void setJihuayongshi(String jihuayongshi) {
		this.jihuayongshi = jihuayongshi;
	}
	
	/**
	 * 获取：计划用时
	 */
	public String getJihuayongshi() {
		return jihuayongshi;
	}
				
	
	/**
	 * 设置：打卡次数
	 */
	 
	public void setDakacishu(Integer dakacishu) {
		this.dakacishu = dakacishu;
	}
	
	/**
	 * 获取：打卡次数
	 */
	public Integer getDakacishu() {
		return dakacishu;
	}
				
	
	/**
	 * 设置：运动目标
	 */
	 
	public void setYundongmubiao(String yundongmubiao) {
		this.yundongmubiao = yundongmubiao;
	}
	
	/**
	 * 获取：运动目标
	 */
	public String getYundongmubiao() {
		return yundongmubiao;
	}
				
	
	/**
	 * 设置：计划详情
	 */
	 
	public void setJihuaxiangqing(String jihuaxiangqing) {
		this.jihuaxiangqing = jihuaxiangqing;
	}
	
	/**
	 * 获取：计划详情
	 */
	public String getJihuaxiangqing() {
		return jihuaxiangqing;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
				
	
	/**
	 * 设置：头像
	 */
	 
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
	}
				
	
	/**
	 * 设置：计划时间
	 */
	 
	public void setJihuashijian(Date jihuashijian) {
		this.jihuashijian = jihuashijian;
	}
	
	/**
	 * 获取：计划时间
	 */
	public Date getJihuashijian() {
		return jihuashijian;
	}
			
}
