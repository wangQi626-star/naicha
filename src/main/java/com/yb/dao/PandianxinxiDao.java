package com.yb.dao;

import com.yb.entity.PandianxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.PandianxinxiVO;
import com.yb.entity.view.PandianxinxiView;


/**
 * 盘点信息
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface PandianxinxiDao extends BaseMapper<PandianxinxiEntity> {
	
	List<PandianxinxiVO> selectListVO(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);
	
	PandianxinxiVO selectVO(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);
	
	List<PandianxinxiView> selectListView(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);

	List<PandianxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);

	
	PandianxinxiView selectView(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);
	

}
