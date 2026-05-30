package com.yb.dao;

import com.yb.entity.WuliaofenleiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.WuliaofenleiVO;
import com.yb.entity.view.WuliaofenleiView;


/**
 * 物料分类
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
public interface WuliaofenleiDao extends BaseMapper<WuliaofenleiEntity> {
	
	List<WuliaofenleiVO> selectListVO(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);
	
	WuliaofenleiVO selectVO(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);
	
	List<WuliaofenleiView> selectListView(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);

	List<WuliaofenleiView> selectListView(Page page,@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);

	
	WuliaofenleiView selectView(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);
	

}
