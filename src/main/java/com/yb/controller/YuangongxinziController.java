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
import com.yb.entity.YuangongxinziEntity;
import com.yb.entity.view.YuangongxinziView;

import com.yb.service.YuangongxinziService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 员工薪资
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:45
 */
@RestController
@RequestMapping("/yuangongxinzi")
public class YuangongxinziController {
    @Autowired
    private YuangongxinziService yuangongxinziService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuangongxinziEntity yuangongxinzi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			yuangongxinzi.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<YuangongxinziEntity> ew = new QueryWrapper<YuangongxinziEntity>();


        //查询结果
		PageUtils page = yuangongxinziService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuangongxinzi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YuangongxinziEntity yuangongxinzi,
                @RequestParam(required = false) Double jibengongzistart,
                @RequestParam(required = false) Double jibengongziend,
                @RequestParam(required = false) Double jiangjinstart,
                @RequestParam(required = false) Double jiangjinend,
                @RequestParam(required = false) Double jixiaostart,
                @RequestParam(required = false) Double jixiaoend,
                @RequestParam(required = false) Double butiestart,
                @RequestParam(required = false) Double butieend,
                @RequestParam(required = false) Double shifagongzistart,
                @RequestParam(required = false) Double shifagongziend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tianjiashijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tianjiashijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<YuangongxinziEntity> ew = new QueryWrapper<YuangongxinziEntity>();
        if(jibengongzistart!=null) ew.ge("jibengongzi", jibengongzistart);
        if(jibengongziend!=null) ew.le("jibengongzi", jibengongziend);
        if(jiangjinstart!=null) ew.ge("jiangjin", jiangjinstart);
        if(jiangjinend!=null) ew.le("jiangjin", jiangjinend);
        if(jixiaostart!=null) ew.ge("jixiao", jixiaostart);
        if(jixiaoend!=null) ew.le("jixiao", jixiaoend);
        if(butiestart!=null) ew.ge("butie", butiestart);
        if(butieend!=null) ew.le("butie", butieend);
        if(shifagongzistart!=null) ew.ge("shifagongzi", shifagongzistart);
        if(shifagongziend!=null) ew.le("shifagongzi", shifagongziend);
        if(tianjiashijianstart!=null) ew.ge("tianjiashijian", tianjiashijianstart);
        if(tianjiashijianend!=null) ew.le("tianjiashijian", tianjiashijianend);

        //查询结果
		PageUtils page = yuangongxinziService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuangongxinzi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuangongxinziEntity yuangongxinzi){
       	QueryWrapper<YuangongxinziEntity> ew = new QueryWrapper<YuangongxinziEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuangongxinzi, "yuangongxinzi"));
        return R.ok().put("data", yuangongxinziService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuangongxinziEntity yuangongxinzi){
        QueryWrapper< YuangongxinziEntity> ew = new QueryWrapper< YuangongxinziEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuangongxinzi, "yuangongxinzi"));
		YuangongxinziView yuangongxinziView =  yuangongxinziService.selectView(ew);
		return R.ok("查询员工薪资成功").put("data", yuangongxinziView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuangongxinziEntity yuangongxinzi = yuangongxinziService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuangongxinzi,deSens);
        return R.ok().put("data", yuangongxinzi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuangongxinziEntity yuangongxinzi = yuangongxinziService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuangongxinzi,deSens);
        return R.ok().put("data", yuangongxinzi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增员工薪资")
    public R save(@RequestBody YuangongxinziEntity yuangongxinzi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongxinzi);
        yuangongxinziService.save(yuangongxinzi);
        return R.ok().put("data",yuangongxinzi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增员工薪资")
    @RequestMapping("/add")
    public R add(@RequestBody YuangongxinziEntity yuangongxinzi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongxinzi);
        yuangongxinziService.save(yuangongxinzi);
        return R.ok().put("data",yuangongxinzi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改员工薪资")
    public R update(@RequestBody YuangongxinziEntity yuangongxinzi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongxinzi);
        //全部更新
        yuangongxinziService.updateById(yuangongxinzi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除员工薪资")
    public R delete(@RequestBody Long[] ids){
        yuangongxinziService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
