package com.yb.entity.model;

import com.yb.entity.YuangongxinziEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 员工薪资
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-31 19:02:45
 */
public class YuangongxinziModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 员工姓名
	 */
	
	private String yuangongxingming;
		
	/**
	 * 职称
	 */
	
	private String zhicheng;
		
	/**
	 * 月份
	 */
	
	private String yuefen;
		
	/**
	 * 基本工资
	 */
	
	private Double jibengongzi;
		
	/**
	 * 奖金
	 */
	
	private Double jiangjin;
		
	/**
	 * 绩效
	 */
	
	private Double jixiao;
		
	/**
	 * 补贴
	 */
	
	private Double butie;
		
	/**
	 * 实发工资
	 */
	
	private Double shifagongzi;
		
	/**
	 * 备注
	 */
	
	private String beizhu;
		
	/**
	 * 添加时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date tianjiashijian;
				
	
	/**
	 * 设置：员工姓名
	 */
	 
	public void setYuangongxingming(String yuangongxingming) {
		this.yuangongxingming = yuangongxingming;
	}
	
	/**
	 * 获取：员工姓名
	 */
	public String getYuangongxingming() {
		return yuangongxingming;
	}
				
	
	/**
	 * 设置：职称
	 */
	 
	public void setZhicheng(String zhicheng) {
		this.zhicheng = zhicheng;
	}
	
	/**
	 * 获取：职称
	 */
	public String getZhicheng() {
		return zhicheng;
	}
				
	
	/**
	 * 设置：月份
	 */
	 
	public void setYuefen(String yuefen) {
		this.yuefen = yuefen;
	}
	
	/**
	 * 获取：月份
	 */
	public String getYuefen() {
		return yuefen;
	}
				
	
	/**
	 * 设置：基本工资
	 */
	 
	public void setJibengongzi(Double jibengongzi) {
		this.jibengongzi = jibengongzi;
	}
	
	/**
	 * 获取：基本工资
	 */
	public Double getJibengongzi() {
		return jibengongzi;
	}
				
	
	/**
	 * 设置：奖金
	 */
	 
	public void setJiangjin(Double jiangjin) {
		this.jiangjin = jiangjin;
	}
	
	/**
	 * 获取：奖金
	 */
	public Double getJiangjin() {
		return jiangjin;
	}
				
	
	/**
	 * 设置：绩效
	 */
	 
	public void setJixiao(Double jixiao) {
		this.jixiao = jixiao;
	}
	
	/**
	 * 获取：绩效
	 */
	public Double getJixiao() {
		return jixiao;
	}
				
	
	/**
	 * 设置：补贴
	 */
	 
	public void setButie(Double butie) {
		this.butie = butie;
	}
	
	/**
	 * 获取：补贴
	 */
	public Double getButie() {
		return butie;
	}
				
	
	/**
	 * 设置：实发工资
	 */
	 
	public void setShifagongzi(Double shifagongzi) {
		this.shifagongzi = shifagongzi;
	}
	
	/**
	 * 获取：实发工资
	 */
	public Double getShifagongzi() {
		return shifagongzi;
	}
				
	
	/**
	 * 设置：备注
	 */
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
	}
				
	
	/**
	 * 设置：添加时间
	 */
	 
	public void setTianjiashijian(Date tianjiashijian) {
		this.tianjiashijian = tianjiashijian;
	}
	
	/**
	 * 获取：添加时间
	 */
	public Date getTianjiashijian() {
		return tianjiashijian;
	}
			
}
