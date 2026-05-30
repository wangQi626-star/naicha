package com.yb.entity.view;

import com.yb.entity.GongyingshangEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 供应商
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
@TableName("gongyingshang")
public class GongyingshangView  extends GongyingshangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GongyingshangView(){
	}
 
 	public GongyingshangView(GongyingshangEntity gongyingshangEntity){
 	try {
			BeanUtils.copyProperties(gongyingshangEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
