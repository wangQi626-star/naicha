package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.NaichaleibieEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.NaichaleibieVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.NaichaleibieView;


/**
 * 奶茶类别
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichaleibieService extends IService<NaichaleibieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NaichaleibieVO> selectListVO(QueryWrapper<NaichaleibieEntity> wrapper);
   	
   	NaichaleibieVO selectVO(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);
   	
   	List<NaichaleibieView> selectListView(QueryWrapper<NaichaleibieEntity> wrapper);
   	
   	NaichaleibieView selectView(@Param("ew") QueryWrapper<NaichaleibieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<NaichaleibieEntity> wrapper);

   	

}

