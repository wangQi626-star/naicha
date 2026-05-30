package com.yb.dao;

import com.yb.entity.RukuwuliaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.RukuwuliaoVO;
import com.yb.entity.view.RukuwuliaoView;


/**
 * 入库物料
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface RukuwuliaoDao extends BaseMapper<RukuwuliaoEntity> {
	
	List<RukuwuliaoVO> selectListVO(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);
	
	RukuwuliaoVO selectVO(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);
	
	List<RukuwuliaoView> selectListView(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);

	List<RukuwuliaoView> selectListView(Page page,@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);

	
	RukuwuliaoView selectView(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);
	

}
