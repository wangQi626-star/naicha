package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import com.yb.service.*;
import com.yb.entity.*;
import com.yb.entity.view.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;
import com.yb.annotation.SysLog;
import com.yb.entity.PandianxinxiEntity;
import com.yb.entity.view.PandianxinxiView;

import com.yb.service.PandianxinxiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 盘点信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/pandianxinxi")
public class PandianxinxiController {
    @Autowired
    private PandianxinxiService pandianxinxiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PandianxinxiEntity pandianxinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			pandianxinxi.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<PandianxinxiEntity> ew = new QueryWrapper<PandianxinxiEntity>();


        //查询结果
		PageUtils page = pandianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pandianxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PandianxinxiEntity pandianxinxi,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date gengxinshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<PandianxinxiEntity> ew = new QueryWrapper<PandianxinxiEntity>();
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(gengxinshijianstart!=null) ew.ge("gengxinshijian", gengxinshijianstart);
        if(gengxinshijianend!=null) ew.le("gengxinshijian", gengxinshijianend);

        //查询结果
		PageUtils page = pandianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pandianxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PandianxinxiEntity pandianxinxi){
       	QueryWrapper<PandianxinxiEntity> ew = new QueryWrapper<PandianxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( pandianxinxi, "pandianxinxi"));
        return R.ok().put("data", pandianxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PandianxinxiEntity pandianxinxi){
        QueryWrapper< PandianxinxiEntity> ew = new QueryWrapper< PandianxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( pandianxinxi, "pandianxinxi"));
		PandianxinxiView pandianxinxiView =  pandianxinxiService.selectView(ew);
		return R.ok("查询盘点信息成功").put("data", pandianxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PandianxinxiEntity pandianxinxi = pandianxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(pandianxinxi,deSens);
        return R.ok().put("data", pandianxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PandianxinxiEntity pandianxinxi = pandianxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(pandianxinxi,deSens);
        return R.ok().put("data", pandianxinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增盘点信息")
    public R save(@RequestBody PandianxinxiEntity pandianxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianxinxi);
        pandianxinxiService.save(pandianxinxi);
        return R.ok().put("data",pandianxinxi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增盘点信息")
    @RequestMapping("/add")
    public R add(@RequestBody PandianxinxiEntity pandianxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianxinxi);
        pandianxinxiService.save(pandianxinxi);
        return R.ok().put("data",pandianxinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改盘点信息")
    public R update(@RequestBody PandianxinxiEntity pandianxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pandianxinxi);
        //全部更新
        pandianxinxiService.updateById(pandianxinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除盘点信息")
    public R delete(@RequestBody Long[] ids){
        pandianxinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
