package com.yb.dao;

import com.yb.entity.NaichashangchengEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.NaichashangchengVO;
import com.yb.entity.view.NaichashangchengView;


/**
 * 奶茶商城
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichashangchengDao extends BaseMapper<NaichashangchengEntity> {
	
	List<NaichashangchengVO> selectListVO(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);
	
	NaichashangchengVO selectVO(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);
	
	List<NaichashangchengView> selectListView(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);

	List<NaichashangchengView> selectListView(Page page,@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);

	
	NaichashangchengView selectView(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);
	

}
