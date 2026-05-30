package com.yb.entity.view;

import com.yb.entity.DiscussnaichashangchengEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 奶茶商城评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-31 19:02:46
 */
@TableName("discussnaichashangcheng")
public class DiscussnaichashangchengView  extends DiscussnaichashangchengEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussnaichashangchengView(){
	}
 
 	public DiscussnaichashangchengView(DiscussnaichashangchengEntity discussnaichashangchengEntity){
 	try {
			BeanUtils.copyProperties(discussnaichashangchengEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
