package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.RukuwuliaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.RukuwuliaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.RukuwuliaoView;


/**
 * 入库物料
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface RukuwuliaoService extends IService<RukuwuliaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<RukuwuliaoVO> selectListVO(QueryWrapper<RukuwuliaoEntity> wrapper);
   	
   	RukuwuliaoVO selectVO(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);
   	
   	List<RukuwuliaoView> selectListView(QueryWrapper<RukuwuliaoEntity> wrapper);
   	
   	RukuwuliaoView selectView(@Param("ew") QueryWrapper<RukuwuliaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<RukuwuliaoEntity> wrapper);

   	

}

