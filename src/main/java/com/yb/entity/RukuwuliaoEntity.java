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
 * 入库物料
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@TableName("rukuwuliao")
@Data
public class RukuwuliaoEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public RukuwuliaoEntity() {
		
	}
	
	public RukuwuliaoEntity(T t) {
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
	 * 物料编号
	 */
	private String wuliaobianhao;
	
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
	 * 供应商
	 */
	private String gongyingshang;
	
	/**
	 * 数量
	 */
	private Integer shuliang;
	
	/**
	 * 成本
	 */
	private Double chengben;
	
	/**
	 * 总金额
	 */
	private Double zongjine;
	
	/**
	 * 入库时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date rukushijian;
	
	/**
	 * 员工工号
	 */
	private String yuangonggonghao;
	
	/**
	 * 员工姓名
	 */
	private String yuangongxingming;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
