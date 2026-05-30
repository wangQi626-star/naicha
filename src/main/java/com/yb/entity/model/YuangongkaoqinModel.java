package com.yb.entity.model;

import com.yb.entity.YuangongkaoqinEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 员工考勤
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public class YuangongkaoqinModel  implements Serializable {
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
	 * 出勤时间
	 */
	
	private String chuqinshijian;
		
	/**
	 * 请假天数
	 */
	
	private String qingjiatianshu;
		
	/**
	 * 平时加班
	 */
	
	private String pingshijiaban;
		
	/**
	 * 周末加班
	 */
	
	private String zhoumojiaban;
		
	/**
	 * 节假日加班
	 */
	
	private String jiejiarijiaban;
		
	/**
	 * 迟到次数
	 */
	
	private String chidaocishu;
		
	/**
	 * 早退次数
	 */
	
	private String zaotuicishu;
		
	/**
	 * 缺勤天数
	 */
	
	private String queqintianshu;
		
	/**
	 * 出差天数
	 */
	
	private String chuchatianshu;
		
	/**
	 * 登记时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date dengjishijian;
		
	/**
	 * 备注
	 */
	
	private String beizhu;
				
	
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
	 * 设置：出勤时间
	 */
	 
	public void setChuqinshijian(String chuqinshijian) {
		this.chuqinshijian = chuqinshijian;
	}
	
	/**
	 * 获取：出勤时间
	 */
	public String getChuqinshijian() {
		return chuqinshijian;
	}
				
	
	/**
	 * 设置：请假天数
	 */
	 
	public void setQingjiatianshu(String qingjiatianshu) {
		this.qingjiatianshu = qingjiatianshu;
	}
	
	/**
	 * 获取：请假天数
	 */
	public String getQingjiatianshu() {
		return qingjiatianshu;
	}
				
	
	/**
	 * 设置：平时加班
	 */
	 
	public void setPingshijiaban(String pingshijiaban) {
		this.pingshijiaban = pingshijiaban;
	}
	
	/**
	 * 获取：平时加班
	 */
	public String getPingshijiaban() {
		return pingshijiaban;
	}
				
	
	/**
	 * 设置：周末加班
	 */
	 
	public void setZhoumojiaban(String zhoumojiaban) {
		this.zhoumojiaban = zhoumojiaban;
	}
	
	/**
	 * 获取：周末加班
	 */
	public String getZhoumojiaban() {
		return zhoumojiaban;
	}
				
	
	/**
	 * 设置：节假日加班
	 */
	 
	public void setJiejiarijiaban(String jiejiarijiaban) {
		this.jiejiarijiaban = jiejiarijiaban;
	}
	
	/**
	 * 获取：节假日加班
	 */
	public String getJiejiarijiaban() {
		return jiejiarijiaban;
	}
				
	
	/**
	 * 设置：迟到次数
	 */
	 
	public void setChidaocishu(String chidaocishu) {
		this.chidaocishu = chidaocishu;
	}
	
	/**
	 * 获取：迟到次数
	 */
	public String getChidaocishu() {
		return chidaocishu;
	}
				
	
	/**
	 * 设置：早退次数
	 */
	 
	public void setZaotuicishu(String zaotuicishu) {
		this.zaotuicishu = zaotuicishu;
	}
	
	/**
	 * 获取：早退次数
	 */
	public String getZaotuicishu() {
		return zaotuicishu;
	}
				
	
	/**
	 * 设置：缺勤天数
	 */
	 
	public void setQueqintianshu(String queqintianshu) {
		this.queqintianshu = queqintianshu;
	}
	
	/**
	 * 获取：缺勤天数
	 */
	public String getQueqintianshu() {
		return queqintianshu;
	}
				
	
	/**
	 * 设置：出差天数
	 */
	 
	public void setChuchatianshu(String chuchatianshu) {
		this.chuchatianshu = chuchatianshu;
	}
	
	/**
	 * 获取：出差天数
	 */
	public String getChuchatianshu() {
		return chuchatianshu;
	}
				
	
	/**
	 * 设置：登记时间
	 */
	 
	public void setDengjishijian(Date dengjishijian) {
		this.dengjishijian = dengjishijian;
	}
	
	/**
	 * 获取：登记时间
	 */
	public Date getDengjishijian() {
		return dengjishijian;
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
			
}
