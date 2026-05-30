package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussnaichashangchengEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussnaichashangchengVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussnaichashangchengView;


/**
 * 奶茶商城评论
 *
 * @author 
 * @email 
 * @date 2026-03-31 19:02:46
 */
public interface DiscussnaichashangchengService extends IService<DiscussnaichashangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussnaichashangchengVO> selectListVO(QueryWrapper<DiscussnaichashangchengEntity> wrapper);
   	
   	DiscussnaichashangchengVO selectVO(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);
   	
   	List<DiscussnaichashangchengView> selectListView(QueryWrapper<DiscussnaichashangchengEntity> wrapper);
   	
   	DiscussnaichashangchengView selectView(@Param("ew") QueryWrapper<DiscussnaichashangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussnaichashangchengEntity> wrapper);

   	

}

