package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.NaichawuliaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.NaichawuliaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.NaichawuliaoView;


/**
 * 奶茶物料
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichawuliaoService extends IService<NaichawuliaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NaichawuliaoVO> selectListVO(QueryWrapper<NaichawuliaoEntity> wrapper);
   	
   	NaichawuliaoVO selectVO(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);
   	
   	List<NaichawuliaoView> selectListView(QueryWrapper<NaichawuliaoEntity> wrapper);
   	
   	NaichawuliaoView selectView(@Param("ew") QueryWrapper<NaichawuliaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<NaichawuliaoEntity> wrapper);

   	

}

