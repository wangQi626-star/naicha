package com.yb.dao;

import com.yb.entity.GongyingshangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.GongyingshangVO;
import com.yb.entity.view.GongyingshangView;


/**
 * 供应商
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
public interface GongyingshangDao extends BaseMapper<GongyingshangEntity> {
	
	List<GongyingshangVO> selectListVO(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);
	
	GongyingshangVO selectVO(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);
	
	List<GongyingshangView> selectListView(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);

	List<GongyingshangView> selectListView(Page page,@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);

	
	GongyingshangView selectView(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);
	

}
