package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.NaichashangchengDao;
import com.yb.entity.NaichashangchengEntity;
import com.yb.service.NaichashangchengService;
import com.yb.entity.vo.NaichashangchengVO;
import com.yb.entity.view.NaichashangchengView;

@Service("naichashangchengService")
public class NaichashangchengServiceImpl extends ServiceImpl<NaichashangchengDao, NaichashangchengEntity> implements NaichashangchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NaichashangchengEntity> page = baseMapper.selectPage(new Query<NaichashangchengEntity>(params).getPage(),new QueryWrapper<NaichashangchengEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<NaichashangchengEntity> wrapper) {
        Page<NaichashangchengEntity> page = baseMapper.selectPage(new Query<NaichashangchengEntity>(params).getPage(),wrapper);
        Page<NaichashangchengView> pageVo = (Page<NaichashangchengView>)page.convert(NaichashangchengView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<NaichashangchengVO> selectListVO(QueryWrapper<NaichashangchengEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NaichashangchengVO selectVO(QueryWrapper<NaichashangchengEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NaichashangchengView> selectListView(QueryWrapper<NaichashangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NaichashangchengView selectView(QueryWrapper<NaichashangchengEntity> wrapper) {
        NaichashangchengEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new NaichashangchengView(entity);
        } else {
            return null;
        }
	}


}
