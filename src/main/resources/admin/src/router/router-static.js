	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import yuangong from '@/views/modules/yuangong/list'
	import gongyingshang from '@/views/modules/gongyingshang/list'
	import wuliaofenlei from '@/views/modules/wuliaofenlei/list'
	import naichawuliao from '@/views/modules/naichawuliao/list'
	import rukuwuliao from '@/views/modules/rukuwuliao/list'
	import chukuwuliao from '@/views/modules/chukuwuliao/list'
	import pandianxinxi from '@/views/modules/pandianxinxi/list'
	import naichaleibie from '@/views/modules/naichaleibie/list'
	import naichashangcheng from '@/views/modules/naichashangcheng/list'
	import yuangongkaoqin from '@/views/modules/yuangongkaoqin/list'
	import yuangongxinzi from '@/views/modules/yuangongxinzi/list'
	import orders from '@/views/modules/orders/list'
	import tongzhigonggao from '@/views/modules/tongzhigonggao/list'
	import syslog from '@/views/modules/syslog/list'
	import cart from '@/views/modules/cart/list'
	import address from '@/views/modules/address/list'
	import chargerecord from '@/views/modules/chargerecord/list'
	import popupremind from '@/views/modules/popupremind/list'
	import users from '@/views/modules/users/list'
	import discussnaichashangcheng from '@/views/modules/discussnaichashangcheng/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/yuangong',
		name: '员工',
		component: yuangong
	}
	,{
		path: '/gongyingshang',
		name: '供应商',
		component: gongyingshang
	}
	,{
		path: '/wuliaofenlei',
		name: '物料分类',
		component: wuliaofenlei
	}
	,{
		path: '/naichawuliao',
		name: '奶茶物料',
		component: naichawuliao
	}
	,{
		path: '/rukuwuliao',
		name: '入库物料',
		component: rukuwuliao
	}
	,{
		path: '/chukuwuliao',
		name: '出库物料',
		component: chukuwuliao
	}
	,{
		path: '/pandianxinxi',
		name: '盘点信息',
		component: pandianxinxi
	}
	,{
		path: '/naichaleibie',
		name: '奶茶类别',
		component: naichaleibie
	}
	,{
		path: '/naichashangcheng',
		name: '奶茶商城',
		component: naichashangcheng
	}
	,{
		path: '/yuangongkaoqin',
		name: '员工考勤',
		component: yuangongkaoqin
	}
	,{
		path: '/yuangongxinzi',
		name: '员工薪资',
		component: yuangongxinzi
	}
	,{
		path: '/orders/:status',
		name: '订单',
		component: orders
	}
	,{
		path: '/ordersstat',
		name: '订单统计',
		component: orders
	}
	,{
		path: '/tongzhigonggao',
		name: '通知公告',
		component: tongzhigonggao
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/cart',
		name: '购物车表',
		component: cart
	}
	,{
		path: '/address',
		name: '地址',
		component: address
	}
	,{
		path: '/chargerecord',
		name: '充值记录表',
		component: chargerecord
	}
	,{
		path: '/popupremind',
		name: '弹窗提醒',
		component: popupremind
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discussnaichashangcheng',
		name: '奶茶商城评论',
		component: discussnaichashangcheng
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
