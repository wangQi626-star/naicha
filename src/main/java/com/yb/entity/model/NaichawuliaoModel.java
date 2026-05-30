package com.yb.entity.model;

import com.yb.entity.NaichawuliaoEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 奶茶物料
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public class NaichawuliaoModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 物料名称
	 */
	
	private String wuliaomingcheng;
		
	/**
	 * 物料分类
	 */
	
	private String wuliaofenlei;
		
	/**
	 * 存放位置
	 */
	
	private String cunfangweizhi;
		
	/**
	 * 售价
	 */
	
	private Double shoujia;
		
	/**
	 * 供应商
	 */
	
	private String gongyingshang;
		
	/**
	 * 成本
	 */
	
	private Double chengben;
		
	/**
	 * 数量
	 */
	
	private Integer shuliang;
		
	/**
	 * 物料详情
	 */
	
	private String wuliaoxiangqing;
				
	
	/**
	 * 设置：物料名称
	 */
	 
	public void setWuliaomingcheng(String wuliaomingcheng) {
		this.wuliaomingcheng = wuliaomingcheng;
	}
	
	/**
	 * 获取：物料名称
	 */
	public String getWuliaomingcheng() {
		return wuliaomingcheng;
	}
				
	
	/**
	 * 设置：物料分类
	 */
	 
	public void setWuliaofenlei(String wuliaofenlei) {
		this.wuliaofenlei = wuliaofenlei;
	}
	
	/**
	 * 获取：物料分类
	 */
	public String getWuliaofenlei() {
		return wuliaofenlei;
	}
				
	
	/**
	 * 设置：存放位置
	 */
	 
	public void setCunfangweizhi(String cunfangweizhi) {
		this.cunfangweizhi = cunfangweizhi;
	}
	
	/**
	 * 获取：存放位置
	 */
	public String getCunfangweizhi() {
		return cunfangweizhi;
	}
				
	
	/**
	 * 设置：售价
	 */
	 
	public void setShoujia(Double shoujia) {
		this.shoujia = shoujia;
	}
	
	/**
	 * 获取：售价
	 */
	public Double getShoujia() {
		return shoujia;
	}
				
	
	/**
	 * 设置：供应商
	 */
	 
	public void setGongyingshang(String gongyingshang) {
		this.gongyingshang = gongyingshang;
	}
	
	/**
	 * 获取：供应商
	 */
	public String getGongyingshang() {
		return gongyingshang;
	}
				
	
	/**
	 * 设置：成本
	 */
	 
	public void setChengben(Double chengben) {
		this.chengben = chengben;
	}
	
	/**
	 * 获取：成本
	 */
	public Double getChengben() {
		return chengben;
	}
				
	
	/**
	 * 设置：数量
	 */
	 
	public void setShuliang(Integer shuliang) {
		this.shuliang = shuliang;
	}
	
	/**
	 * 获取：数量
	 */
	public Integer getShuliang() {
		return shuliang;
	}
				
	
	/**
	 * 设置：物料详情
	 */
	 
	public void setWuliaoxiangqing(String wuliaoxiangqing) {
		this.wuliaoxiangqing = wuliaoxiangqing;
	}
	
	/**
	 * 获取：物料详情
	 */
	public String getWuliaoxiangqing() {
		return wuliaoxiangqing;
	}
			
}
