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
import com.yb.entity.NaichawuliaoEntity;
import com.yb.entity.view.NaichawuliaoView;

import com.yb.service.NaichawuliaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 奶茶物料
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/naichawuliao")
public class NaichawuliaoController {
    @Autowired
    private NaichawuliaoService naichawuliaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,NaichawuliaoEntity naichawuliao,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<NaichawuliaoEntity> ew = new QueryWrapper<NaichawuliaoEntity>();


        //查询结果
		PageUtils page = naichawuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichawuliao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,NaichawuliaoEntity naichawuliao,
                @RequestParam(required = false) Double shoujiastart,
                @RequestParam(required = false) Double shoujiaend,
                @RequestParam(required = false) Double chengbenstart,
                @RequestParam(required = false) Double chengbenend,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<NaichawuliaoEntity> ew = new QueryWrapper<NaichawuliaoEntity>();
        if(shoujiastart!=null) ew.ge("shoujia", shoujiastart);
        if(shoujiaend!=null) ew.le("shoujia", shoujiaend);
        if(chengbenstart!=null) ew.ge("chengben", chengbenstart);
        if(chengbenend!=null) ew.le("chengben", chengbenend);
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);

        //查询结果
		PageUtils page = naichawuliaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichawuliao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( NaichawuliaoEntity naichawuliao){
       	QueryWrapper<NaichawuliaoEntity> ew = new QueryWrapper<NaichawuliaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( naichawuliao, "naichawuliao"));
        return R.ok().put("data", naichawuliaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(NaichawuliaoEntity naichawuliao){
        QueryWrapper< NaichawuliaoEntity> ew = new QueryWrapper< NaichawuliaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( naichawuliao, "naichawuliao"));
		NaichawuliaoView naichawuliaoView =  naichawuliaoService.selectView(ew);
		return R.ok("查询奶茶物料成功").put("data", naichawuliaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        NaichawuliaoEntity naichawuliao = naichawuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichawuliao,deSens);
        return R.ok().put("data", naichawuliao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        NaichawuliaoEntity naichawuliao = naichawuliaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichawuliao,deSens);
        return R.ok().put("data", naichawuliao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增奶茶物料")
    public R save(@RequestBody NaichawuliaoEntity naichawuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichawuliao);
        naichawuliaoService.save(naichawuliao);
        return R.ok().put("data",naichawuliao.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增奶茶物料")
    @RequestMapping("/add")
    public R add(@RequestBody NaichawuliaoEntity naichawuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichawuliao);
        naichawuliaoService.save(naichawuliao);
        return R.ok().put("data",naichawuliao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改奶茶物料")
    public R update(@RequestBody NaichawuliaoEntity naichawuliao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichawuliao);
        //全部更新
        naichawuliaoService.updateById(naichawuliao);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除奶茶物料")
    public R delete(@RequestBody Long[] ids){
        naichawuliaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request,
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {

        QueryWrapper<NaichawuliaoEntity> wrapper = new QueryWrapper<NaichawuliaoEntity>();

        // 从map中获取remindStart和remindEnd，组装提醒过滤条件
        Object remindStart = map.get("remindstart") != null ? map.get("remindstart").toString() : null;
        Object remindEnd = map.get("remindend") != null ? map.get("remindend").toString() : null;
    switch (type) {
        case "1":

            if (remindStart != null && remindEnd != null) {
                if (Double.parseDouble(remindStart.toString()) < Double.parseDouble(remindEnd.toString())) {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart).le(columnName, remindEnd));
                } else {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart).or().le(columnName, remindEnd));
                }
            } else if (remindStart == null && remindEnd != null) {
                wrapper.and(wrapper1 -> wrapper1.le(columnName, remindEnd));
            } else if (remindStart != null && remindEnd == null) {
                wrapper.and(wrapper1 -> wrapper1.ge(columnName, remindStart));
            }
            break;
        case "2":
            Date startDate;
            Date endDate;
            if (null != remindStart) {
                Calendar c = Calendar.getInstance();
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, Integer.parseInt(remindStart.toString()));
                startDate = c.getTime();
            } else {
                startDate = null;
            }
            if (null != remindEnd) {
                Calendar c = Calendar.getInstance();
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, Integer.parseInt(remindEnd.toString()));
                endDate = c.getTime();
            } else {
                endDate = null;
            }
            if (startDate != null && endDate != null) {
                if (startDate.before(endDate)) {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate).le(columnName, endDate));
                } else {
                    wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate).or().le(columnName, endDate));
                }
            } else if (startDate == null && endDate != null) {
                wrapper.and(wrapper1 -> wrapper1.le(columnName, endDate));
            } else if (startDate != null && endDate == null) {
                wrapper.and(wrapper1 -> wrapper1.ge(columnName, startDate));
            }
            break;
        case "3":
            wrapper.and(wrapper1 -> wrapper1.in(columnName, Arrays.asList(remindStart.toString().replace("，",",").split(","))));
            break;
    }

        //根据条件，查询结果
        List<NaichawuliaoEntity> list = naichawuliaoService.list(wrapper);
        Map<String,Object> res= new HashMap<>();
        res.put("count", list.size());
        res.put("data",list.stream().map(NaichawuliaoEntity::getWuliaomingcheng).collect(Collectors.toList()));
        return R.ok(res);
	}




    // hasAlipay:否




}
