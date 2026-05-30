package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.GongyingshangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.GongyingshangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.GongyingshangView;


/**
 * 供应商
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
public interface GongyingshangService extends IService<GongyingshangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongyingshangVO> selectListVO(QueryWrapper<GongyingshangEntity> wrapper);
   	
   	GongyingshangVO selectVO(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);
   	
   	List<GongyingshangView> selectListView(QueryWrapper<GongyingshangEntity> wrapper);
   	
   	GongyingshangView selectView(@Param("ew") QueryWrapper<GongyingshangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<GongyingshangEntity> wrapper);

   	

}

