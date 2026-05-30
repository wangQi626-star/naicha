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
import com.yb.entity.YuangongkaoqinEntity;
import com.yb.entity.view.YuangongkaoqinView;

import com.yb.service.YuangongkaoqinService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 员工考勤
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/yuangongkaoqin")
public class YuangongkaoqinController {
    @Autowired
    private YuangongkaoqinService yuangongkaoqinService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuangongkaoqinEntity yuangongkaoqin,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			yuangongkaoqin.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<YuangongkaoqinEntity> ew = new QueryWrapper<YuangongkaoqinEntity>();


        //查询结果
		PageUtils page = yuangongkaoqinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuangongkaoqin), params), params));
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
    public R list(@RequestParam Map<String, Object> params,YuangongkaoqinEntity yuangongkaoqin,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<YuangongkaoqinEntity> ew = new QueryWrapper<YuangongkaoqinEntity>();
        if(dengjishijianstart!=null) ew.ge("dengjishijian", dengjishijianstart);
        if(dengjishijianend!=null) ew.le("dengjishijian", dengjishijianend);

        //查询结果
		PageUtils page = yuangongkaoqinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuangongkaoqin), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuangongkaoqinEntity yuangongkaoqin){
       	QueryWrapper<YuangongkaoqinEntity> ew = new QueryWrapper<YuangongkaoqinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuangongkaoqin, "yuangongkaoqin"));
        return R.ok().put("data", yuangongkaoqinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuangongkaoqinEntity yuangongkaoqin){
        QueryWrapper< YuangongkaoqinEntity> ew = new QueryWrapper< YuangongkaoqinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuangongkaoqin, "yuangongkaoqin"));
		YuangongkaoqinView yuangongkaoqinView =  yuangongkaoqinService.selectView(ew);
		return R.ok("查询员工考勤成功").put("data", yuangongkaoqinView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuangongkaoqinEntity yuangongkaoqin = yuangongkaoqinService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuangongkaoqin,deSens);
        return R.ok().put("data", yuangongkaoqin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuangongkaoqinEntity yuangongkaoqin = yuangongkaoqinService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yuangongkaoqin,deSens);
        return R.ok().put("data", yuangongkaoqin);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增员工考勤")
    public R save(@RequestBody YuangongkaoqinEntity yuangongkaoqin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongkaoqin);
        yuangongkaoqinService.save(yuangongkaoqin);
        return R.ok().put("data",yuangongkaoqin.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增员工考勤")
    @RequestMapping("/add")
    public R add(@RequestBody YuangongkaoqinEntity yuangongkaoqin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongkaoqin);
        yuangongkaoqinService.save(yuangongkaoqin);
        return R.ok().put("data",yuangongkaoqin.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改员工考勤")
    public R update(@RequestBody YuangongkaoqinEntity yuangongkaoqin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuangongkaoqin);
        //全部更新
        yuangongkaoqinService.updateById(yuangongkaoqin);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除员工考勤")
    public R delete(@RequestBody Long[] ids){
        yuangongkaoqinService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
