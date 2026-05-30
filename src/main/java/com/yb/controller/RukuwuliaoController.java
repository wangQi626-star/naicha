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
import com.yb.entity.RukuwuliaoEntity;
import com.yb.entity.view.RukuwuliaoView;

import com.yb.service.RukuwuliaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 入库物料
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/rukuwuliao")
public class RukuwuliaoController {
    @Autowired
    private RukuwuliaoService rukuwuliaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RukuwuliaoEntity rukuwuliao,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date rukushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date rukushijianend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			rukuwuliao.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<RukuwuliaoEntity> ew = new QueryWrapper<RukuwuliaoEntity>();
        if(rukushijianstart!=null) ew.ge("rukushijian", rukushijianstart);
        if(rukushijianend!=null) ew.le("rukushijian", rukushijianend);


        //查询结果
		PageUtils page = rukuwuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, rukuwuliao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,RukuwuliaoEntity rukuwuliao,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) Double chengbenstart,
                @RequestParam(required = false) Double chengbenend,
                @RequestParam(required = false) Double zongjinestart,
                @RequestParam(required = false) Double zongjineend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date rukushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date rukushijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<RukuwuliaoEntity> ew = new QueryWrapper<RukuwuliaoEntity>();
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(chengbenstart!=null) ew.ge("chengben", chengbenstart);
        if(chengbenend!=null) ew.le("chengben", chengbenend);
        if(zongjinestart!=null) ew.ge("zongjine", zongjinestart);
        if(zongjineend!=null) ew.le("zongjine", zongjineend);
        if(rukushijianstart!=null) ew.ge("rukushijian", rukushijianstart);
        if(rukushijianend!=null) ew.le("rukushijian", rukushijianend);

        //查询结果
		PageUtils page = rukuwuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, rukuwuliao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( RukuwuliaoEntity rukuwuliao){
       	QueryWrapper<RukuwuliaoEntity> ew = new QueryWrapper<RukuwuliaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( rukuwuliao, "rukuwuliao"));
        return R.ok().put("data", rukuwuliaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RukuwuliaoEntity rukuwuliao){
        QueryWrapper< RukuwuliaoEntity> ew = new QueryWrapper< RukuwuliaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( rukuwuliao, "rukuwuliao"));
		RukuwuliaoView rukuwuliaoView =  rukuwuliaoService.selectView(ew);
		return R.ok("查询入库物料成功").put("data", rukuwuliaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RukuwuliaoEntity rukuwuliao = rukuwuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(rukuwuliao,deSens);
        return R.ok().put("data", rukuwuliao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RukuwuliaoEntity rukuwuliao = rukuwuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(rukuwuliao,deSens);
        return R.ok().put("data", rukuwuliao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增入库物料")
    public R save(@RequestBody RukuwuliaoEntity rukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(rukuwuliao);
        rukuwuliaoService.save(rukuwuliao);
        return R.ok().put("data",rukuwuliao.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增入库物料")
    @RequestMapping("/add")
    public R add(@RequestBody RukuwuliaoEntity rukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(rukuwuliao);
        rukuwuliaoService.save(rukuwuliao);
        return R.ok().put("data",rukuwuliao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改入库物料")
    public R update(@RequestBody RukuwuliaoEntity rukuwuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(rukuwuliao);
        //全部更新
        rukuwuliaoService.updateById(rukuwuliao);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除入库物料")
    public R delete(@RequestBody Long[] ids){
        rukuwuliaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
