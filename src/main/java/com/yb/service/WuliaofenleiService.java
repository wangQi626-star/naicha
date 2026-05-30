package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.WuliaofenleiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.WuliaofenleiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.WuliaofenleiView;


/**
 * 物料分类
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
public interface WuliaofenleiService extends IService<WuliaofenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WuliaofenleiVO> selectListVO(QueryWrapper<WuliaofenleiEntity> wrapper);
   	
   	WuliaofenleiVO selectVO(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);
   	
   	List<WuliaofenleiView> selectListView(QueryWrapper<WuliaofenleiEntity> wrapper);
   	
   	WuliaofenleiView selectView(@Param("ew") QueryWrapper<WuliaofenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<WuliaofenleiEntity> wrapper);

   	

}

