package com.yb.dao;

import com.yb.entity.NaichawuliaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.NaichawuliaoVO;
import com.yb.entity.view.NaichawuliaoView;


/**
 * 奶茶物料
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichawuliaoDao extends BaseMapper<NaichawuliaoEntity> {
	
	List<NaichawuliaoVO> selectListVO(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);
	
	NaichawuliaoVO selectVO(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);
	
	List<NaichawuliaoView> selectListView(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);

	List<NaichawuliaoView> selectListView(Page page,@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);

	
	NaichawuliaoView selectView(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);
	

}
