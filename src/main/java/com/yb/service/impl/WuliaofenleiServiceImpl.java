package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.WuliaofenleiDao;
import com.yb.entity.WuliaofenleiEntity;
import com.yb.service.WuliaofenleiService;
import com.yb.entity.vo.WuliaofenleiVO;
import com.yb.entity.view.WuliaofenleiView;

@Service("wuliaofenleiService")
public class WuliaofenleiServiceImpl extends ServiceImpl<WuliaofenleiDao, WuliaofenleiEntity> implements WuliaofenleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WuliaofenleiEntity> page = baseMapper.selectPage(new Query<WuliaofenleiEntity>(params).getPage(),new QueryWrapper<WuliaofenleiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<WuliaofenleiEntity> wrapper) {
        Page<WuliaofenleiEntity> page = baseMapper.selectPage(new Query<WuliaofenleiEntity>(params).getPage(),wrapper);
        Page<WuliaofenleiView> pageVo = (Page<WuliaofenleiView>)page.convert(WuliaofenleiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<WuliaofenleiVO> selectListVO(QueryWrapper<WuliaofenleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public WuliaofenleiVO selectVO(QueryWrapper<WuliaofenleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<WuliaofenleiView> selectListView(QueryWrapper<WuliaofenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WuliaofenleiView selectView(QueryWrapper<WuliaofenleiEntity> wrapper) {
        WuliaofenleiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new WuliaofenleiView(entity);
        } else {
            return null;
        }
	}


}
