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
 * 员工薪资
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:45
 */
@TableName("yuangongxinzi")
@Data
public class YuangongxinziEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YuangongxinziEntity() {
		
	}
	
	public YuangongxinziEntity(T t) {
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
	 * 员工工号
	 */
	private String yuangonggonghao;
	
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
