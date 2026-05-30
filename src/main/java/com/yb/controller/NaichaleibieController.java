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
import com.yb.entity.NaichaleibieEntity;
import com.yb.entity.view.NaichaleibieView;

import com.yb.service.NaichaleibieService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 奶茶类别
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/naichaleibie")
public class NaichaleibieController {
    @Autowired
    private NaichaleibieService naichaleibieService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,NaichaleibieEntity naichaleibie,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<NaichaleibieEntity> ew = new QueryWrapper<NaichaleibieEntity>();


        //查询结果
		PageUtils page = naichaleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichaleibie), params), params));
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
    public R list(@RequestParam Map<String, Object> params,NaichaleibieEntity naichaleibie,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<NaichaleibieEntity> ew = new QueryWrapper<NaichaleibieEntity>();

        //查询结果
		PageUtils page = naichaleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichaleibie), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( NaichaleibieEntity naichaleibie){
       	QueryWrapper<NaichaleibieEntity> ew = new QueryWrapper<NaichaleibieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( naichaleibie, "naichaleibie"));
        return R.ok().put("data", naichaleibieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(NaichaleibieEntity naichaleibie){
        QueryWrapper< NaichaleibieEntity> ew = new QueryWrapper< NaichaleibieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( naichaleibie, "naichaleibie"));
		NaichaleibieView naichaleibieView =  naichaleibieService.selectView(ew);
		return R.ok("查询奶茶类别成功").put("data", naichaleibieView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        NaichaleibieEntity naichaleibie = naichaleibieService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichaleibie,deSens);
        return R.ok().put("data", naichaleibie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        NaichaleibieEntity naichaleibie = naichaleibieService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichaleibie,deSens);
        return R.ok().put("data", naichaleibie);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增奶茶类别")
    public R save(@RequestBody NaichaleibieEntity naichaleibie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(naichaleibieService.count(new QueryWrapper<NaichaleibieEntity>().eq("naichaleibie", naichaleibie.getNaichaleibie()))>0) {
            return R.error("奶茶类别已存在");
        }
        //ValidatorUtils.validateEntity(naichaleibie);
        naichaleibieService.save(naichaleibie);
        return R.ok().put("data",naichaleibie.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增奶茶类别")
    @RequestMapping("/add")
    public R add(@RequestBody NaichaleibieEntity naichaleibie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(naichaleibieService.count(new QueryWrapper<NaichaleibieEntity>().eq("naichaleibie", naichaleibie.getNaichaleibie()))>0) {
            return R.error("奶茶类别已存在");
        }
        //ValidatorUtils.validateEntity(naichaleibie);
        naichaleibieService.save(naichaleibie);
        return R.ok().put("data",naichaleibie.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改奶茶类别")
    public R update(@RequestBody NaichaleibieEntity naichaleibie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichaleibie);
        //验证字段唯一性，否则返回错误信息
        if(naichaleibieService.count(new QueryWrapper<NaichaleibieEntity>().ne("id", naichaleibie.getId()).eq("naichaleibie", naichaleibie.getNaichaleibie()))>0) {
            return R.error("奶茶类别已存在");
        }
        //全部更新
        naichaleibieService.updateById(naichaleibie);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除奶茶类别")
    public R delete(@RequestBody Long[] ids){
        naichaleibieService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
