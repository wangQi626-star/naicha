package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.NaichashangchengEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.NaichashangchengVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.NaichashangchengView;


/**
 * 奶茶商城
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
public interface NaichashangchengService extends IService<NaichashangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NaichashangchengVO> selectListVO(QueryWrapper<NaichashangchengEntity> wrapper);
   	
   	NaichashangchengVO selectVO(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);
   	
   	List<NaichashangchengView> selectListView(QueryWrapper<NaichashangchengEntity> wrapper);
   	
   	NaichashangchengView selectView(@Param("ew") QueryWrapper<NaichashangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<NaichashangchengEntity> wrapper);

   	

}

