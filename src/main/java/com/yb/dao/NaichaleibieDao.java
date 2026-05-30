package com.yb.dao;

import com.yb.entity.NaichaleibieEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.NaichaleibieVO;
import com.yb.entity.view.NaichaleibieView;


/**
 * 奶茶类别
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichaleibieDao extends BaseMapper<NaichaleibieEntity> {
	
	List<NaichaleibieVO> selectListVO(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);
	
	NaichaleibieVO selectVO(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);
	
	List<NaichaleibieView> selectListView(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);

	List<NaichaleibieView> selectListView(Page page,@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);

	
	NaichaleibieView selectView(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);
	

}
