package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.GongyingshangDao;
import com.yb.entity.GongyingshangEntity;
import com.yb.service.GongyingshangService;
import com.yb.entity.vo.GongyingshangVO;
import com.yb.entity.view.GongyingshangView;

@Service("gongyingshangService")
public class GongyingshangServiceImpl extends ServiceImpl<GongyingshangDao, GongyingshangEntity> implements GongyingshangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GongyingshangEntity> page = baseMapper.selectPage(new Query<GongyingshangEntity>(params).getPage(),new QueryWrapper<GongyingshangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<GongyingshangEntity> wrapper) {
        Page<GongyingshangEntity> page = baseMapper.selectPage(new Query<GongyingshangEntity>(params).getPage(),wrapper);
        Page<GongyingshangView> pageVo = (Page<GongyingshangView>)page.convert(GongyingshangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<GongyingshangVO> selectListVO(QueryWrapper<GongyingshangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GongyingshangVO selectVO(QueryWrapper<GongyingshangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GongyingshangView> selectListView(QueryWrapper<GongyingshangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GongyingshangView selectView(QueryWrapper<GongyingshangEntity> wrapper) {
        GongyingshangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new GongyingshangView(entity);
        } else {
            return null;
        }
	}


}
