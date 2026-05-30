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
 * 供应商
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
@TableName("gongyingshang")
@Data
public class GongyingshangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public GongyingshangEntity() {
		
	}
	
	public GongyingshangEntity(T t) {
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
	 * 供应商
	 */
	private String gongyingshang;
	
	/**
	 * 地址
	 */
	private String dizhi;
	
	/**
	 * 联系电话
	 */
	private String lianxidianhua;
	
	/**
	 * 负责人姓名
	 */
	private String fuzerenxingming;
	
	/**
	 * 注销产品
	 */
	private String zhuxiaochanpin;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
