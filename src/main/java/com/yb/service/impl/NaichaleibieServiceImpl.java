package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.NaichaleibieDao;
import com.yb.entity.NaichaleibieEntity;
import com.yb.service.NaichaleibieService;
import com.yb.entity.vo.NaichaleibieVO;
import com.yb.entity.view.NaichaleibieView;

@Service("naichaleibieService")
public class NaichaleibieServiceImpl extends ServiceImpl<NaichaleibieDao, NaichaleibieEntity> implements NaichaleibieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NaichaleibieEntity> page = baseMapper.selectPage(new Query<NaichaleibieEntity>(params).getPage(),new QueryWrapper<NaichaleibieEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<NaichaleibieEntity> wrapper) {
        Page<NaichaleibieEntity> page = baseMapper.selectPage(new Query<NaichaleibieEntity>(params).getPage(),wrapper);
        Page<NaichaleibieView> pageVo = (Page<NaichaleibieView>)page.convert(NaichaleibieView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<NaichaleibieVO> selectListVO(QueryWrapper<NaichaleibieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NaichaleibieVO selectVO(QueryWrapper<NaichaleibieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NaichaleibieView> selectListView(QueryWrapper<NaichaleibieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NaichaleibieView selectView(QueryWrapper<NaichaleibieEntity> wrapper) {
        NaichaleibieEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new NaichaleibieView(entity);
        } else {
            return null;
        }
	}


}
