package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.PandianxinxiDao;
import com.yb.entity.PandianxinxiEntity;
import com.yb.service.PandianxinxiService;
import com.yb.entity.vo.PandianxinxiVO;
import com.yb.entity.view.PandianxinxiView;

@Service("pandianxinxiService")
public class PandianxinxiServiceImpl extends ServiceImpl<PandianxinxiDao, PandianxinxiEntity> implements PandianxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PandianxinxiEntity> page = baseMapper.selectPage(new Query<PandianxinxiEntity>(params).getPage(),new QueryWrapper<PandianxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<PandianxinxiEntity> wrapper) {
        Page<PandianxinxiEntity> page = baseMapper.selectPage(new Query<PandianxinxiEntity>(params).getPage(),wrapper);
        Page<PandianxinxiView> pageVo = (Page<PandianxinxiView>)page.convert(PandianxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<PandianxinxiVO> selectListVO(QueryWrapper<PandianxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PandianxinxiVO selectVO(QueryWrapper<PandianxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PandianxinxiView> selectListView(QueryWrapper<PandianxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PandianxinxiView selectView(QueryWrapper<PandianxinxiEntity> wrapper) {
        PandianxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new PandianxinxiView(entity);
        } else {
            return null;
        }
	}


}
