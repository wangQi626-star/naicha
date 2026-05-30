package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChukuwuliaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChukuwuliaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChukuwuliaoView;


/**
 * 出库物料
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface ChukuwuliaoService extends IService<ChukuwuliaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChukuwuliaoVO> selectListVO(QueryWrapper<ChukuwuliaoEntity> wrapper);
   	
   	ChukuwuliaoVO selectVO(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);
   	
   	List<ChukuwuliaoView> selectListView(QueryWrapper<ChukuwuliaoEntity> wrapper);
   	
   	ChukuwuliaoView selectView(@Param("ew") QueryWrapper<ChukuwuliaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChukuwuliaoEntity> wrapper);

   	

}

