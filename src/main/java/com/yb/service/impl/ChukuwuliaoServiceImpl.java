package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChukuwuliaoDao;
import com.yb.entity.ChukuwuliaoEntity;
import com.yb.service.ChukuwuliaoService;
import com.yb.entity.vo.ChukuwuliaoVO;
import com.yb.entity.view.ChukuwuliaoView;

@Service("chukuwuliaoService")
public class ChukuwuliaoServiceImpl extends ServiceImpl<ChukuwuliaoDao, ChukuwuliaoEntity> implements ChukuwuliaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChukuwuliaoEntity> page = baseMapper.selectPage(new Query<ChukuwuliaoEntity>(params).getPage(),new QueryWrapper<ChukuwuliaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChukuwuliaoEntity> wrapper) {
        Page<ChukuwuliaoEntity> page = baseMapper.selectPage(new Query<ChukuwuliaoEntity>(params).getPage(),wrapper);
        Page<ChukuwuliaoView> pageVo = (Page<ChukuwuliaoView>)page.convert(ChukuwuliaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChukuwuliaoVO> selectListVO(QueryWrapper<ChukuwuliaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChukuwuliaoVO selectVO(QueryWrapper<ChukuwuliaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChukuwuliaoView> selectListView(QueryWrapper<ChukuwuliaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChukuwuliaoView selectView(QueryWrapper<ChukuwuliaoEntity> wrapper) {
        ChukuwuliaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChukuwuliaoView(entity);
        } else {
            return null;
        }
	}


}
