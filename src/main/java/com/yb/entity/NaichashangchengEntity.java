package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 奶茶商城
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@TableName("naichashangcheng")
@Data
public class NaichashangchengEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public NaichashangchengEntity() {
		
	}
	
	public NaichashangchengEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 奶茶名称
	 */
	private String naichamingcheng;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
