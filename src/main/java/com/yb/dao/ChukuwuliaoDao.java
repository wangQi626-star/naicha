package com.yb.dao;

import com.yb.entity.ChukuwuliaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChukuwuliaoVO;
import com.yb.entity.view.ChukuwuliaoView;


/**
 * 出库物料
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface ChukuwuliaoDao extends BaseMapper<ChukuwuliaoEntity> {
	
	List<ChukuwuliaoVO> selectListVO(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);
	
	ChukuwuliaoVO selectVO(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);
	
	List<ChukuwuliaoView> selectListView(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);

	List<ChukuwuliaoView> selectListView(Page page,@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);

	
	ChukuwuliaoView selectView(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);
	

}
