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
import com.yb.utils.UserBasedCollaborativeFiltering;
import com.yb.algorithm.recommend.RecommendAlgorithmFactory;
import com.yb.entity.NaichashangchengEntity;
import com.yb.entity.view.NaichashangchengView;

import com.yb.service.NaichashangchengService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 奶茶商城
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-31 19:02:44
 */
@RestController
@RequestMapping("/naichashangcheng")
public class NaichashangchengController {
    @Autowired
    private NaichashangchengService naichashangchengService;

    @Autowired
    private StoreupService storeupService;

    @Autowired
    private OrdersService ordersService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,NaichashangchengEntity naichashangcheng,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			naichashangcheng.setYuangonggonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<NaichashangchengEntity> ew = new QueryWrapper<NaichashangchengEntity>();
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);


        //查询结果
		PageUtils page = naichashangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichashangcheng), params), params));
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
    public R list(@RequestParam Map<String, Object> params,NaichashangchengEntity naichashangcheng,
                @RequestParam(required = false) Double onelimittimesstart,
                @RequestParam(required = false) Double onelimittimesend,
                @RequestParam(required = false) Double alllimittimesstart,
                @RequestParam(required = false) Double alllimittimesend,
                @RequestParam(required = false) Double salesstart,
                @RequestParam(required = false) Double salesend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date clicktimeend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double pricestart,
                @RequestParam(required = false) Double priceend,
                @RequestParam(required = false) Double onshelvesstart,
                @RequestParam(required = false) Double onshelvesend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<NaichashangchengEntity> ew = new QueryWrapper<NaichashangchengEntity>();
        if(onelimittimesstart!=null) ew.ge("onelimittimes", onelimittimesstart);
        if(onelimittimesend!=null) ew.le("onelimittimes", onelimittimesend);
        if(alllimittimesstart!=null) ew.ge("alllimittimes", alllimittimesstart);
        if(alllimittimesend!=null) ew.le("alllimittimes", alllimittimesend);
        if(salesstart!=null) ew.ge("sales", salesstart);
        if(salesend!=null) ew.le("sales", salesend);
        if(clicktimestart!=null) ew.ge("clicktime", clicktimestart);
        if(clicktimeend!=null) ew.le("clicktime", clicktimeend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(pricestart!=null) ew.ge("price", pricestart);
        if(priceend!=null) ew.le("price", priceend);
        if(onshelvesstart!=null) ew.ge("onshelves", onshelvesstart);
        if(onshelvesend!=null) ew.le("onshelves", onshelvesend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = naichashangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichashangcheng), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( NaichashangchengEntity naichashangcheng){
       	QueryWrapper<NaichashangchengEntity> ew = new QueryWrapper<NaichashangchengEntity>();
      	ew.allEq(MPUtil.allEQMapPre( naichashangcheng, "naichashangcheng"));
        return R.ok().put("data", naichashangchengService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(NaichashangchengEntity naichashangcheng){
        QueryWrapper< NaichashangchengEntity> ew = new QueryWrapper< NaichashangchengEntity>();
 		ew.allEq(MPUtil.allEQMapPre( naichashangcheng, "naichashangcheng"));
		NaichashangchengView naichashangchengView =  naichashangchengService.selectView(ew);
		return R.ok("查询奶茶商城成功").put("data", naichashangchengView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        NaichashangchengEntity naichashangcheng = naichashangchengService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichashangcheng,deSens);
        return R.ok().put("data", naichashangcheng);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        NaichashangchengEntity naichashangcheng = naichashangchengService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(naichashangcheng,deSens);
        return R.ok().put("data", naichashangcheng);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增奶茶商城")
    public R save(@RequestBody NaichashangchengEntity naichashangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichashangcheng);
        naichashangchengService.save(naichashangcheng);
        return R.ok().put("data",naichashangcheng.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增奶茶商城")
    @RequestMapping("/add")
    public R add(@RequestBody NaichashangchengEntity naichashangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichashangcheng);
        naichashangchengService.save(naichashangcheng);
        return R.ok().put("data",naichashangcheng.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改奶茶商城")
    public R update(@RequestBody NaichashangchengEntity naichashangcheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(naichashangcheng);
        //全部更新
        naichashangchengService.updateById(naichashangcheng);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除奶茶商城")
    public R delete(@RequestBody Long[] ids){
        naichashangchengService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,NaichashangchengEntity naichashangcheng, HttpServletRequest request,String pre){
        QueryWrapper<NaichashangchengEntity> ew = new QueryWrapper<NaichashangchengEntity>();
        ew.eq("onshelves","1");
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = naichashangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichashangcheng), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 协同算法（基于用户的协同算法：购买、收藏、关注）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,NaichashangchengEntity naichashangcheng, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        Integer limit = params.get("limit") == null ? 10 : Integer.parseInt(params.get("limit").toString());
        //用户行为数据
        List<RecommendAlgorithmFactory.UserBehavior> userBehaviors = new ArrayList<>();
        // 查询订单数据
        userBehaviors.addAll(ordersService.list(new QueryWrapper<>()).stream().map(order -> {
            return new RecommendAlgorithmFactory.UserBehavior(order.getUserid(), order.getGoodid());
        }).collect(Collectors.toList()));
        // 查询收藏/关注数据
        userBehaviors.addAll(storeupService.list(new QueryWrapper<StoreupEntity>().eq("type", 1 ).eq("tablename", "naichashangcheng")).stream().map(storeup -> {
            return new RecommendAlgorithmFactory.UserBehavior(storeup.getUserid(), storeup.getRefid());
        }).collect(Collectors.toList()));
        // 根据物品推荐用户
        // 用协 算法推荐物品id
        List<Long> recommendations = RecommendAlgorithmFactory.buildUserItemMatrix(userBehaviors).recommendItems(Long.parseLong(userId), limit);
        // 输出推荐结果
        System.out.println("Recommendations for " + userId + ":");
        recommendations.forEach(recommendation -> System.out.println(recommendation));
        QueryWrapper<NaichashangchengEntity> ew = new QueryWrapper<NaichashangchengEntity>();

        ew.eq("onshelves","1");
        if(recommendations!=null && recommendations.size()>0) {
            ew.in("id", recommendations);
            ew.last("order by FIELD(id, "+String.join(",", recommendations.stream().map(String::valueOf).collect(Collectors.toList()))+")");
        }
        // 根据协同结果查询结果并返回
        PageUtils page = naichashangchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, naichashangcheng), params), params));
        List<NaichashangchengEntity> pageList = (List<NaichashangchengEntity>)page.getList();
        if(recommendations!=null && recommendations.size()>0 && pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new QueryWrapper<NaichashangchengEntity>();
            ew.notIn("id", recommendations);
            ew.orderByAsc("id");
            ew.last("limit "+toAddNum);
            pageList.addAll(naichashangchengService.list(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);
        return R.ok().put("data", page);
    }


    // hasAlipay:否




}
