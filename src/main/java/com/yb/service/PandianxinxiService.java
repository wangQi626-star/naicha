package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.PandianxinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.PandianxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.PandianxinxiView;


/**
 * 盘点信息
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface PandianxinxiService extends IService<PandianxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PandianxinxiVO> selectListVO(QueryWrapper<PandianxinxiEntity> wrapper);
   	
   	PandianxinxiVO selectVO(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);
   	
   	List<PandianxinxiView> selectListView(QueryWrapper<PandianxinxiEntity> wrapper);
   	
   	PandianxinxiView selectView(@Param("ew") QueryWrapper<PandianxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<PandianxinxiEntity> wrapper);

   	

}

