import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import AddrList from '../pages/shop-address/list'
import AddrAdd from '../pages/shop-address/addOrUpdate'
import Order from '../pages/shop-order/list'
import OrderConfirm from '../pages/shop-order/confirm'
import Cart from '../pages/shop-cart/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import yuangongList from '../pages/yuangong/list'
import yuangongDetail from '../pages/yuangong/detail'
import yuangongAdd from '../pages/yuangong/add'
import gongyingshangList from '../pages/gongyingshang/list'
import gongyingshangDetail from '../pages/gongyingshang/detail'
import gongyingshangAdd from '../pages/gongyingshang/add'
import wuliaofenleiList from '../pages/wuliaofenlei/list'
import wuliaofenleiDetail from '../pages/wuliaofenlei/detail'
import wuliaofenleiAdd from '../pages/wuliaofenlei/add'
import naichawuliaoList from '../pages/naichawuliao/list'
import naichawuliaoDetail from '../pages/naichawuliao/detail'
import naichawuliaoAdd from '../pages/naichawuliao/add'
import rukuwuliaoList from '../pages/rukuwuliao/list'
import rukuwuliaoDetail from '../pages/rukuwuliao/detail'
import rukuwuliaoAdd from '../pages/rukuwuliao/add'
import chukuwuliaoList from '../pages/chukuwuliao/list'
import chukuwuliaoDetail from '../pages/chukuwuliao/detail'
import chukuwuliaoAdd from '../pages/chukuwuliao/add'
import pandianxinxiList from '../pages/pandianxinxi/list'
import pandianxinxiDetail from '../pages/pandianxinxi/detail'
import pandianxinxiAdd from '../pages/pandianxinxi/add'
import naichaleibieList from '../pages/naichaleibie/list'
import naichaleibieDetail from '../pages/naichaleibie/detail'
import naichaleibieAdd from '../pages/naichaleibie/add'
import naichashangchengList from '../pages/naichashangcheng/list'
import naichashangchengDetail from '../pages/naichashangcheng/detail'
import naichashangchengAdd from '../pages/naichashangcheng/add'
import yuangongkaoqinList from '../pages/yuangongkaoqin/list'
import yuangongkaoqinDetail from '../pages/yuangongkaoqin/detail'
import yuangongkaoqinAdd from '../pages/yuangongkaoqin/add'
import yuangongxinziList from '../pages/yuangongxinzi/list'
import yuangongxinziDetail from '../pages/yuangongxinzi/detail'
import yuangongxinziAdd from '../pages/yuangongxinzi/add'
import tongzhigonggaoList from '../pages/tongzhigonggao/list'
import tongzhigonggaoDetail from '../pages/tongzhigonggao/detail'
import tongzhigonggaoAdd from '../pages/tongzhigonggao/add'
import chargerecordList from '../pages/chargerecord/list'
import chargerecordDetail from '../pages/chargerecord/detail'
import chargerecordAdd from '../pages/chargerecord/add'
import popupremindList from '../pages/popupremind/list'
import popupremindDetail from '../pages/popupremind/detail'
import popupremindAdd from '../pages/popupremind/add'
import discussnaichashangchengList from '../pages/discussnaichashangcheng/list'
import discussnaichashangchengDetail from '../pages/discussnaichashangcheng/detail'
import discussnaichashangchengAdd from '../pages/discussnaichashangcheng/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
                {
                    path: 'shop-address/list',
                    component: AddrList
                },
                {
                    path: 'shop-address/addOrUpdate',
                    component: AddrAdd
                },
				{
					path: 'shop-order/order',
					component: Order
				},
				{
					path: 'cart',
					component: Cart
				},
				{
					path: 'shop-order/orderConfirm',
					component: OrderConfirm
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'yuangong',
					component: yuangongList
				},
				{
					path: 'yuangongDetail',
					component: yuangongDetail
				},
				{
					path: 'yuangongAdd',
					component: yuangongAdd
				},
				{
					path: 'gongyingshang',
					component: gongyingshangList
				},
				{
					path: 'gongyingshangDetail',
					component: gongyingshangDetail
				},
				{
					path: 'gongyingshangAdd',
					component: gongyingshangAdd
				},
				{
					path: 'wuliaofenlei',
					component: wuliaofenleiList
				},
				{
					path: 'wuliaofenleiDetail',
					component: wuliaofenleiDetail
				},
				{
					path: 'wuliaofenleiAdd',
					component: wuliaofenleiAdd
				},
				{
					path: 'naichawuliao',
					component: naichawuliaoList
				},
				{
					path: 'naichawuliaoDetail',
					component: naichawuliaoDetail
				},
				{
					path: 'naichawuliaoAdd',
					component: naichawuliaoAdd
				},
				{
					path: 'rukuwuliao',
					component: rukuwuliaoList
				},
				{
					path: 'rukuwuliaoDetail',
					component: rukuwuliaoDetail
				},
				{
					path: 'rukuwuliaoAdd',
					component: rukuwuliaoAdd
				},
				{
					path: 'chukuwuliao',
					component: chukuwuliaoList
				},
				{
					path: 'chukuwuliaoDetail',
					component: chukuwuliaoDetail
				},
				{
					path: 'chukuwuliaoAdd',
					component: chukuwuliaoAdd
				},
				{
					path: 'pandianxinxi',
					component: pandianxinxiList
				},
				{
					path: 'pandianxinxiDetail',
					component: pandianxinxiDetail
				},
				{
					path: 'pandianxinxiAdd',
					component: pandianxinxiAdd
				},
				{
					path: 'naichaleibie',
					component: naichaleibieList
				},
				{
					path: 'naichaleibieDetail',
					component: naichaleibieDetail
				},
				{
					path: 'naichaleibieAdd',
					component: naichaleibieAdd
				},
				{
					path: 'naichashangcheng',
					component: naichashangchengList
				},
				{
					path: 'naichashangchengDetail',
					component: naichashangchengDetail
				},
				{
					path: 'naichashangchengAdd',
					component: naichashangchengAdd
				},
				{
					path: 'yuangongkaoqin',
					component: yuangongkaoqinList
				},
				{
					path: 'yuangongkaoqinDetail',
					component: yuangongkaoqinDetail
				},
				{
					path: 'yuangongkaoqinAdd',
					component: yuangongkaoqinAdd
				},
				{
					path: 'yuangongxinzi',
					component: yuangongxinziList
				},
				{
					path: 'yuangongxinziDetail',
					component: yuangongxinziDetail
				},
				{
					path: 'yuangongxinziAdd',
					component: yuangongxinziAdd
				},
				{
					path: 'tongzhigonggao',
					component: tongzhigonggaoList
				},
				{
					path: 'tongzhigonggaoDetail',
					component: tongzhigonggaoDetail
				},
				{
					path: 'tongzhigonggaoAdd',
					component: tongzhigonggaoAdd
				},
				{
					path: 'chargerecord',
					component: chargerecordList
				},
				{
					path: 'chargerecordDetail',
					component: chargerecordDetail
				},
				{
					path: 'chargerecordAdd',
					component: chargerecordAdd
				},
				{
					path: 'popupremind',
					component: popupremindList
				},
				{
					path: 'popupremindDetail',
					component: popupremindDetail
				},
				{
					path: 'popupremindAdd',
					component: popupremindAdd
				},
				{
					path: 'discussnaichashangcheng',
					component: discussnaichashangchengList
				},
				{
					path: 'discussnaichashangchengDetail',
					component: discussnaichashangchengDetail
				},
				{
					path: 'discussnaichashangchengAdd',
					component: discussnaichashangchengAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
