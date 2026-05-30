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
import com.yb.entity.WuliaofenleiEntity;
import com.yb.entity.view.WuliaofenleiView;

import com.yb.service.WuliaofenleiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 物料分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:43
 */
@RestController
@RequestMapping("/wuliaofenlei")
public class WuliaofenleiController {
    @Autowired
    private WuliaofenleiService wuliaofenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WuliaofenleiEntity wuliaofenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<WuliaofenleiEntity> ew = new QueryWrapper<WuliaofenleiEntity>();


        //查询结果
		PageUtils page = wuliaofenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuliaofenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,WuliaofenleiEntity wuliaofenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<WuliaofenleiEntity> ew = new QueryWrapper<WuliaofenleiEntity>();

        //查询结果
		PageUtils page = wuliaofenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuliaofenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WuliaofenleiEntity wuliaofenlei){
       	QueryWrapper<WuliaofenleiEntity> ew = new QueryWrapper<WuliaofenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wuliaofenlei, "wuliaofenlei"));
        return R.ok().put("data", wuliaofenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WuliaofenleiEntity wuliaofenlei){
        QueryWrapper< WuliaofenleiEntity> ew = new QueryWrapper< WuliaofenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wuliaofenlei, "wuliaofenlei"));
		WuliaofenleiView wuliaofenleiView =  wuliaofenleiService.selectView(ew);
		return R.ok("查询物料分类成功").put("data", wuliaofenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WuliaofenleiEntity wuliaofenlei = wuliaofenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuliaofenlei,deSens);
        return R.ok().put("data", wuliaofenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WuliaofenleiEntity wuliaofenlei = wuliaofenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuliaofenlei,deSens);
        return R.ok().put("data", wuliaofenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增物料分类")
    public R save(@RequestBody WuliaofenleiEntity wuliaofenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(wuliaofenleiService.count(new QueryWrapper<WuliaofenleiEntity>().eq("wuliaofenlei", wuliaofenlei.getWuliaofenlei()))>0) {
            return R.error("物料分类已存在");
        }
        //ValidatorUtils.validateEntity(wuliaofenlei);
        wuliaofenleiService.save(wuliaofenlei);
        return R.ok().put("data",wuliaofenlei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增物料分类")
    @RequestMapping("/add")
    public R add(@RequestBody WuliaofenleiEntity wuliaofenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(wuliaofenleiService.count(new QueryWrapper<WuliaofenleiEntity>().eq("wuliaofenlei", wuliaofenlei.getWuliaofenlei()))>0) {
            return R.error("物料分类已存在");
        }
        //ValidatorUtils.validateEntity(wuliaofenlei);
        wuliaofenleiService.save(wuliaofenlei);
        return R.ok().put("data",wuliaofenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改物料分类")
    public R update(@RequestBody WuliaofenleiEntity wuliaofenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuliaofenlei);
        //验证字段唯一性，否则返回错误信息
        if(wuliaofenleiService.count(new QueryWrapper<WuliaofenleiEntity>().ne("id", wuliaofenlei.getId()).eq("wuliaofenlei", wuliaofenlei.getWuliaofenlei()))>0) {
            return R.error("物料分类已存在");
        }
        //全部更新
        wuliaofenleiService.updateById(wuliaofenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除物料分类")
    public R delete(@RequestBody Long[] ids){
        wuliaofenleiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
