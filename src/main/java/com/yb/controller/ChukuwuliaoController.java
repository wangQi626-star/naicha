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
import com.yb.entity.ChukuwuliaoEntity;
import com.yb.entity.view.ChukuwuliaoView;

import com.yb.service.ChukuwuliaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 出库物料
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/chukuwuliao")
public class ChukuwuliaoController {
    @Autowired
    private ChukuwuliaoService chukuwuliaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChukuwuliaoEntity chukuwuliao,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chukushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chukushijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			chukuwuliao.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ChukuwuliaoEntity> ew = new QueryWrapper<ChukuwuliaoEntity>();
        if(chukushijianstart!=null) ew.ge("chukushijian", chukushijianstart);
        if(chukushijianend!=null) ew.le("chukushijian", chukushijianend);


        //查询结果
		PageUtils page = chukuwuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chukuwuliao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChukuwuliaoEntity chukuwuliao,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) Double shoujiastart,
                @RequestParam(required = false) Double shoujiaend,
                @RequestParam(required = false) Double zongjinrongstart,
                @RequestParam(required = false) Double zongjinrongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chukushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date chukushijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChukuwuliaoEntity> ew = new QueryWrapper<ChukuwuliaoEntity>();
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(shoujiastart!=null) ew.ge("shoujia", shoujiastart);
        if(shoujiaend!=null) ew.le("shoujia", shoujiaend);
        if(zongjinrongstart!=null) ew.ge("zongjinrong", zongjinrongstart);
        if(zongjinrongend!=null) ew.le("zongjinrong", zongjinrongend);
        if(chukushijianstart!=null) ew.ge("chukushijian", chukushijianstart);
        if(chukushijianend!=null) ew.le("chukushijian", chukushijianend);

        //查询结果
		PageUtils page = chukuwuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chukuwuliao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChukuwuliaoEntity chukuwuliao){
       	QueryWrapper<ChukuwuliaoEntity> ew = new QueryWrapper<ChukuwuliaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chukuwuliao, "chukuwuliao"));
        return R.ok().put("data", chukuwuliaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChukuwuliaoEntity chukuwuliao){
        QueryWrapper< ChukuwuliaoEntity> ew = new QueryWrapper< ChukuwuliaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chukuwuliao, "chukuwuliao"));
		ChukuwuliaoView chukuwuliaoView =  chukuwuliaoService.selectView(ew);
		return R.ok("查询出库物料成功").put("data", chukuwuliaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChukuwuliaoEntity chukuwuliao = chukuwuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chukuwuliao,deSens);
        return R.ok().put("data", chukuwuliao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChukuwuliaoEntity chukuwuliao = chukuwuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chukuwuliao,deSens);
        return R.ok().put("data", chukuwuliao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增出库物料")
    public R save(@RequestBody ChukuwuliaoEntity chukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chukuwuliao);
        chukuwuliaoService.save(chukuwuliao);
        return R.ok().put("data",chukuwuliao.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增出库物料")
    @RequestMapping("/add")
    public R add(@RequestBody ChukuwuliaoEntity chukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chukuwuliao);
        chukuwuliaoService.save(chukuwuliao);
        return R.ok().put("data",chukuwuliao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改出库物料")
    public R update(@RequestBody ChukuwuliaoEntity chukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chukuwuliao);
        //全部更新
        chukuwuliaoService.updateById(chukuwuliao);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除出库物料")
    public R delete(@RequestBody Long[] ids){
        chukuwuliaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
