package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussnaichashangchengDao;
import com.yb.entity.DiscussnaichashangchengEntity;
import com.yb.service.DiscussnaichashangchengService;
import com.yb.entity.vo.DiscussnaichashangchengVO;
import com.yb.entity.view.DiscussnaichashangchengView;

@Service("discussnaichashangchengService")
public class DiscussnaichashangchengServiceImpl extends ServiceImpl<DiscussnaichashangchengDao, DiscussnaichashangchengEntity> implements DiscussnaichashangchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussnaichashangchengEntity> page = baseMapper.selectPage(new Query<DiscussnaichashangchengEntity>(params).getPage(),new QueryWrapper<DiscussnaichashangchengEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussnaichashangchengEntity> wrapper) {
        Page<DiscussnaichashangchengEntity> page = baseMapper.selectPage(new Query<DiscussnaichashangchengEntity>(params).getPage(),wrapper);
        Page<DiscussnaichashangchengView> pageVo = (Page<DiscussnaichashangchengView>)page.convert(DiscussnaichashangchengView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussnaichashangchengVO> selectListVO(QueryWrapper<DiscussnaichashangchengEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussnaichashangchengVO selectVO(QueryWrapper<DiscussnaichashangchengEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussnaichashangchengView> selectListView(QueryWrapper<DiscussnaichashangchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussnaichashangchengView selectView(QueryWrapper<DiscussnaichashangchengEntity> wrapper) {
        DiscussnaichashangchengEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussnaichashangchengView(entity);
        } else {
            return null;
        }
	}


}
