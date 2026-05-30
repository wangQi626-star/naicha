package com.yb.entity.model;

import com.yb.entity.NaichashangchengEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 奶茶商城
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public class NaichashangchengModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 奶茶类别
	 */
	
	private String naichaleibie;
		
	/**
	 * 奶茶图片
	 */
	
	private String naichatupian;
		
	/**
	 * 饮品规格
	 */
	
	private String yinpinguige;
		
	/**
	 * 奶茶口味
	 */
	
	private String naichakouwei;
		
	/**
	 * 奶茶特色
	 */
	
	private String naichatese;
		
	/**
	 * 单限
	 */
	
	private Integer onelimittimes;
		
	/**
	 * 库存
	 */
	
	private Integer alllimittimes;
		
	/**
	 * 配料表
	 */
	
	private String peiliaobiao;
		
	/**
	 * 奶茶介绍
	 */
	
	private String naichajieshao;
		
	/**
	 * 员工工号
	 */
	
	private String yuangonggonghao;
		
	/**
	 * 员工姓名
	 */
	
	private String yuangongxingming;
		
	/**
	 * 销售
	 */
	
	private Integer sales;
		
	/**
	 * 最近点击时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date clicktime;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 价格
	 */
	
	private Double price;
		
	/**
	 * 是否上架(1:上架，0:下架)
	 */
	
	private Integer onshelves;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：奶茶类别
	 */
	 
	public void setNaichaleibie(String naichaleibie) {
		this.naichaleibie = naichaleibie;
	}
	
	/**
	 * 获取：奶茶类别
	 */
	public String getNaichaleibie() {
		return naichaleibie;
	}
				
	
	/**
	 * 设置：奶茶图片
	 */
	 
	public void setNaichatupian(String naichatupian) {
		this.naichatupian = naichatupian;
	}
	
	/**
	 * 获取：奶茶图片
	 */
	public String getNaichatupian() {
		return naichatupian;
	}
				
	
	/**
	 * 设置：饮品规格
	 */
	 
	public void setYinpinguige(String yinpinguige) {
		this.yinpinguige = yinpinguige;
	}
	
	/**
	 * 获取：饮品规格
	 */
	public String getYinpinguige() {
		return yinpinguige;
	}
				
	
	/**
	 * 设置：奶茶口味
	 */
	 
	public void setNaichakouwei(String naichakouwei) {
		this.naichakouwei = naichakouwei;
	}
	
	/**
	 * 获取：奶茶口味
	 */
	public String getNaichakouwei() {
		return naichakouwei;
	}
				
	
	/**
	 * 设置：奶茶特色
	 */
	 
	public void setNaichatese(String naichatese) {
		this.naichatese = naichatese;
	}
	
	/**
	 * 获取：奶茶特色
	 */
	public String getNaichatese() {
		return naichatese;
	}
				
	
	/**
	 * 设置：单限
	 */
	 
	public void setOnelimittimes(Integer onelimittimes) {
		this.onelimittimes = onelimittimes;
	}
	
	/**
	 * 获取：单限
	 */
	public Integer getOnelimittimes() {
		return onelimittimes;
	}
				
	
	/**
	 * 设置：库存
	 */
	 
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	
	/**
	 * 获取：库存
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
	}
				
	
	/**
	 * 设置：配料表
	 */
	 
	public void setPeiliaobiao(String peiliaobiao) {
		this.peiliaobiao = peiliaobiao;
	}
	
	/**
	 * 获取：配料表
	 */
	public String getPeiliaobiao() {
		return peiliaobiao;
	}
				
	
	/**
	 * 设置：奶茶介绍
	 */
	 
	public void setNaichajieshao(String naichajieshao) {
		this.naichajieshao = naichajieshao;
	}
	
	/**
	 * 获取：奶茶介绍
	 */
	public String getNaichajieshao() {
		return naichajieshao;
	}
				
	
	/**
	 * 设置：员工工号
	 */
	 
	public void setYuangonggonghao(String yuangonggonghao) {
		this.yuangonggonghao = yuangonggonghao;
	}
	
	/**
	 * 获取：员工工号
	 */
	public String getYuangonggonghao() {
		return yuangonggonghao;
	}
				
	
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
	 * 设置：销售
	 */
	 
	public void setSales(Integer sales) {
		this.sales = sales;
	}
	
	/**
	 * 获取：销售
	 */
	public Integer getSales() {
		return sales;
	}
				
	
	/**
	 * 设置：最近点击时间
	 */
	 
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：价格
	 */
	 
	public void setPrice(Double price) {
		this.price = price;
	}
	
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
				
	
	/**
	 * 设置：是否上架(1:上架，0:下架)
	 */
	 
	public void setOnshelves(Integer onshelves) {
		this.onshelves = onshelves;
	}
	
	/**
	 * 获取：是否上架(1:上架，0:下架)
	 */
	public Integer getOnshelves() {
		return onshelves;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
