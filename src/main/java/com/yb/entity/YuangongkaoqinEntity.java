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
 * 员工考勤
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@TableName("yuangongkaoqin")
@Data
public class YuangongkaoqinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YuangongkaoqinEntity() {
		
	}
	
	public YuangongkaoqinEntity(T t) {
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
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
