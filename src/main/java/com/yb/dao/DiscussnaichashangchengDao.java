package com.yb.dao;

import com.yb.entity.DiscussnaichashangchengEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussnaichashangchengVO;
import com.yb.entity.view.DiscussnaichashangchengView;


/**
 * 奶茶商城评论
 * 
 * @author 
 * @email 
 * @date 2026-03-31 19:02:46
 */
public interface DiscussnaichashangchengDao extends BaseMapper<DiscussnaichashangchengEntity> {
	
	List<DiscussnaichashangchengVO> selectListVO(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);
	
	DiscussnaichashangchengVO selectVO(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);
	
	List<DiscussnaichashangchengView> selectListView(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);

	List<DiscussnaichashangchengView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);

	
	DiscussnaichashangchengView selectView(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);
	

}
