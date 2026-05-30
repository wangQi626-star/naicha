package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.NaichawuliaoDao;
import com.yb.entity.NaichawuliaoEntity;
import com.yb.service.NaichawuliaoService;
import com.yb.entity.vo.NaichawuliaoVO;
import com.yb.entity.view.NaichawuliaoView;

@Service("naichawuliaoService")
public class NaichawuliaoServiceImpl extends ServiceImpl<NaichawuliaoDao, NaichawuliaoEntity> implements NaichawuliaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NaichawuliaoEntity> page = baseMapper.selectPage(new Query<NaichawuliaoEntity>(params).getPage(),new QueryWrapper<NaichawuliaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<NaichawuliaoEntity> wrapper) {
        Page<NaichawuliaoEntity> page = baseMapper.selectPage(new Query<NaichawuliaoEntity>(params).getPage(),wrapper);
        Page<NaichawuliaoView> pageVo = (Page<NaichawuliaoView>)page.convert(NaichawuliaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<NaichawuliaoVO> selectListVO(QueryWrapper<NaichawuliaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NaichawuliaoVO selectVO(QueryWrapper<NaichawuliaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NaichawuliaoView> selectListView(QueryWrapper<NaichawuliaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NaichawuliaoView selectView(QueryWrapper<NaichawuliaoEntity> wrapper) {
        NaichawuliaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new NaichawuliaoView(entity);
        } else {
            return null;
        }
	}


}
