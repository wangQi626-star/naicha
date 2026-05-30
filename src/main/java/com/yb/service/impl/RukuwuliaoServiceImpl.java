package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.RukuwuliaoDao;
import com.yb.entity.RukuwuliaoEntity;
import com.yb.service.RukuwuliaoService;
import com.yb.entity.vo.RukuwuliaoVO;
import com.yb.entity.view.RukuwuliaoView;

@Service("rukuwuliaoService")
public class RukuwuliaoServiceImpl extends ServiceImpl<RukuwuliaoDao, RukuwuliaoEntity> implements RukuwuliaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<RukuwuliaoEntity> page = baseMapper.selectPage(new Query<RukuwuliaoEntity>(params).getPage(),new QueryWrapper<RukuwuliaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<RukuwuliaoEntity> wrapper) {
        Page<RukuwuliaoEntity> page = baseMapper.selectPage(new Query<RukuwuliaoEntity>(params).getPage(),wrapper);
        Page<RukuwuliaoView> pageVo = (Page<RukuwuliaoView>)page.convert(RukuwuliaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<RukuwuliaoVO> selectListVO(QueryWrapper<RukuwuliaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public RukuwuliaoVO selectVO(QueryWrapper<RukuwuliaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<RukuwuliaoView> selectListView(QueryWrapper<RukuwuliaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public RukuwuliaoView selectView(QueryWrapper<RukuwuliaoEntity> wrapper) {
        RukuwuliaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new RukuwuliaoView(entity);
        } else {
            return null;
        }
	}


}
