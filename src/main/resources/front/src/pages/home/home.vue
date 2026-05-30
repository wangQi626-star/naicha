<template>
	<div class="home-preview">




		<!-- 商品推荐 -->
		<div id="animate_recommendnaichashangcheng" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">奶茶商城推荐</span>
				<span class="recommend_subhead">{{'naichashangcheng'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式三 -->
			<div class="list list3 index-pv1">
				<div class="swiper-container" id="recommendnaichashangcheng">
					<div class="swiper-wrapper">
						<div class="swiper-slide animation-box" v-for="(item,index) in naichashangchengRecommend" :key="index" @click="toDetail('naichashangchengDetail', item)">
							<img :name="item.id" v-if="preHttp(item.naichatupian)&&preHttp2(item.naichatupian)" :src="item.naichatupian" alt="" />
							<img :name="item.id" v-else-if="preHttp(item.naichatupian)" :src="item.naichatupian.split(',')[0]" alt="" />
							<img :name="item.id" v-else :src="baseUrl + (item.naichatupian?item.naichatupian.split(',')[0]:'')" alt="" />
							<div class="name line1">{{item.naichamingcheng}}</div>
							<div class="name line1">{{item.naichaleibie}}</div>
							<div class="price">￥{{item.price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian17"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{item.addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{item.yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{item.storeupnum}}</span>
							</div>
						</div>
					</div>
					<!-- 如果需要导航按钮 -->
					<div class="swiper-button-prev"></div>
					<div class="swiper-button-next"></div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('naichashangcheng')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
		<!-- 特价商品 -->
		<div id="animate_listnaichashangcheng" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">奶茶商城排行榜</span>
				<span class="list_subhead">{{'naichashangcheng'.toUpperCase()}} SHOW</span>
			</div>
			<!-- 样式八 -->
			<div class="list list8 index-pv1">
				<div class="list-body-left">
					<div v-if="naichashangchengList.length>0" @click="toDetail('naichashangchengDetail', naichashangchengList[0])" class="list-item1 animation-box">
						<img v-if="preHttp(naichashangchengList[0].naichatupian)" :src="naichashangchengList[0].naichatupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (naichashangchengList[0].naichatupian?naichashangchengList[0].naichatupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{naichashangchengList[0].naichamingcheng}}</div>
							<div class="name">{{naichashangchengList[0].naichaleibie}}</div>
							<div class="price">￥{{naichashangchengList[0].price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{naichashangchengList[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{naichashangchengList[0].yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{naichashangchengList[0].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="naichashangchengList.length>1" @click="toDetail('naichashangchengDetail', naichashangchengList[1])" class="list-item2 animation-box">
						<img v-if="preHttp(naichashangchengList[1].naichatupian)" :src="naichashangchengList[1].naichatupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (naichashangchengList[1].naichatupian?naichashangchengList[1].naichatupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{naichashangchengList[1].naichamingcheng}}</div>
							<div class="name">{{naichashangchengList[1].naichaleibie}}</div>
							<div class="price">￥{{naichashangchengList[1].price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{naichashangchengList[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{naichashangchengList[1].yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{naichashangchengList[1].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="naichashangchengList.length>2" @click="toDetail('naichashangchengDetail', naichashangchengList[2])" class="list-item3 animation-box">
						<img v-if="preHttp(naichashangchengList[2].naichatupian)" :src="naichashangchengList[2].naichatupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (naichashangchengList[2].naichatupian?naichashangchengList[2].naichatupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{naichashangchengList[2].naichamingcheng}}</div>
							<div class="name">{{naichashangchengList[2].naichaleibie}}</div>
							<div class="price">￥{{naichashangchengList[2].price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{naichashangchengList[2].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{naichashangchengList[2].yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{naichashangchengList[2].storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="naichashangchengList.length>3" @click="toDetail('naichashangchengDetail', naichashangchengList[3])" class="list-item1 animation-box">
						<img v-if="preHttp(naichashangchengList[3].naichatupian)" :src="naichashangchengList[3].naichatupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (naichashangchengList[3].naichatupian?naichashangchengList[3].naichatupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{naichashangchengList[3].naichamingcheng}}</div>
							<div class="name">{{naichashangchengList[3].naichaleibie}}</div>
							<div class="price">￥{{naichashangchengList[3].price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{naichashangchengList[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{naichashangchengList[3].yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{naichashangchengList[3].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="naichashangchengList.length>4" @click="toDetail('naichashangchengDetail', naichashangchengList[4])" class="list-item2 animation-box">
						<img v-if="preHttp(naichashangchengList[4].naichatupian)" :src="naichashangchengList[4].naichatupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (naichashangchengList[4].naichatupian?naichashangchengList[4].naichatupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{naichashangchengList[4].naichamingcheng}}</div>
							<div class="name">{{naichashangchengList[4].naichaleibie}}</div>
							<div class="price">￥{{naichashangchengList[4].price}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{naichashangchengList[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{naichashangchengList[4].yuangonggonghao}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{naichashangchengList[4].storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('naichashangcheng')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listtongzhigonggao" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">通知公告展示</span>
				<span class="list_subhead">{{'tongzhigonggao'.toUpperCase()}} SHOW</span>
			</div>
			<!-- 样式八 -->
			<div class="list list8 index-pv1">
				<div class="list-body-left">
					<div v-if="tongzhigonggaoList.length>0" @click="toDetail('tongzhigonggaoDetail', tongzhigonggaoList[0])" class="list-item1 animation-box">
						<img v-if="preHttp(tongzhigonggaoList[0].fengmian)" :src="tongzhigonggaoList[0].fengmian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (tongzhigonggaoList[0].fengmian?tongzhigonggaoList[0].fengmian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{tongzhigonggaoList[0].gonggaobiaoti}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{tongzhigonggaoList[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{tongzhigonggaoList[0].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="tongzhigonggaoList.length>1" @click="toDetail('tongzhigonggaoDetail', tongzhigonggaoList[1])" class="list-item2 animation-box">
						<img v-if="preHttp(tongzhigonggaoList[1].fengmian)" :src="tongzhigonggaoList[1].fengmian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (tongzhigonggaoList[1].fengmian?tongzhigonggaoList[1].fengmian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{tongzhigonggaoList[1].gonggaobiaoti}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{tongzhigonggaoList[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{tongzhigonggaoList[1].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="tongzhigonggaoList.length>2" @click="toDetail('tongzhigonggaoDetail', tongzhigonggaoList[2])" class="list-item3 animation-box">
						<img v-if="preHttp(tongzhigonggaoList[2].fengmian)" :src="tongzhigonggaoList[2].fengmian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (tongzhigonggaoList[2].fengmian?tongzhigonggaoList[2].fengmian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{tongzhigonggaoList[2].gonggaobiaoti}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{tongzhigonggaoList[2].addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{tongzhigonggaoList[2].storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="tongzhigonggaoList.length>3" @click="toDetail('tongzhigonggaoDetail', tongzhigonggaoList[3])" class="list-item1 animation-box">
						<img v-if="preHttp(tongzhigonggaoList[3].fengmian)" :src="tongzhigonggaoList[3].fengmian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (tongzhigonggaoList[3].fengmian?tongzhigonggaoList[3].fengmian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{tongzhigonggaoList[3].gonggaobiaoti}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{tongzhigonggaoList[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{tongzhigonggaoList[3].storeupnum}}</span>
							</div>
						</div>
					</div>
					<div v-if="tongzhigonggaoList.length>4" @click="toDetail('tongzhigonggaoDetail', tongzhigonggaoList[4])" class="list-item2 animation-box">
						<img v-if="preHttp(tongzhigonggaoList[4].fengmian)" :src="tongzhigonggaoList[4].fengmian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (tongzhigonggaoList[4].fengmian?tongzhigonggaoList[4].fengmian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{tongzhigonggaoList[4].gonggaobiaoti}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{tongzhigonggaoList[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{tongzhigonggaoList[4].storeupnum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('tongzhigonggao')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				naichashangchengRecommend: [],

				naichashangchengList: [],
				tongzhigonggaoList: [],




			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendnaichashangcheng',css:'animate__'},
					{id:'animate_listnaichashangcheng',css:'animate__'},
					{id:'animate_listtongzhigonggao',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "naichashangcheng/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "naichashangcheng/autoSort2";
				}
				data = {
					page: 1,
					limit: 8,
					onshelves: 1,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.naichashangchengRecommend = res.data.data.list;
						let options = {"observer":true,"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"observeParents":true,"loop":false,"slidesPerView":"4","speed":500,"spaceBetween":30,"autoplay":{"delay":3000,"disableOnInteraction":false}}
						options.pagination = {el:'null'}
						if(options.slidesPerView) {
							options.slidesPerView = Number(options.slidesPerView);
						}
						if(options.spaceBetween) {
							options.spaceBetween = Number(options.spaceBetween);
						}
						this.$nextTick(() => {
							new Swiper('#recommendnaichashangcheng', options)
						})
					}
				});
			
				data = {
					page: 1,
					limit: 5,
					onshelves: 1,
				}
				data['sort'] = 'sales'
				data['order']= 'desc'

				this.$http.get('naichashangcheng/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.naichashangchengList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 5,
				}

				this.$http.get('tongzhigonggao/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.tongzhigonggaoList = res.data.data.list;
					}
				});
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		margin: 0 auto;
		overflow: hidden;
		background: #FFF;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.recommend {
			padding: 20px 10% 60px;
			margin: 0 auto 0;
			background: #FFF;
			width: 100%;
			position: relative;
			order: 4;
			.recommend_title_box {
				margin: 0 0 30px 0;
				background: url(http://codegen.caihongy.cn/20251222/0a20f16d3d584f75b0b47a63e3efdab0.png) no-repeat bottom;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				.recommend_title {
					padding: 0;
					color: #000;
					background: none;
					display: block;
					width: 100%;
					font-size: 25px;
					line-height: 1.5;
					text-align: center;
					order: 2;
				}
				.recommend_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: auto;
					font-size: 30px;
					line-height: 30px;
					text-align: center;
					order: 1;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list3 {
				.swiper-container {
					padding: 0px 0 0;
					margin: 0px 0 0;
					color: #999;
					background: none;
					width: 100%;
					font-size: 14px;
					position: relative;
					height: auto;
					.swiper-slide {
						cursor: pointer;
						border: 0px solid #eee;
						border-radius: 0px;
						padding: 0;
						background: #136946;
						position: relative;
						box-sizing: border-box;
						img{
							object-fit: cover;
							width: 100%;
							height: 350px;
						}
						.name {
							padding: 0 0px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							background: none;
							font-weight: 500;
							display: block;
							width: 100%;
							font-size: 16px;
							line-height: 40px;
							text-overflow: ellipsis;
							text-align: center;
						}
						.price {
							padding: 0 10px;
							color: #FFC400;
							display: block;
							font-size: 16px;
							line-height: 2;
						}
						.time_item {
							padding: 0 0px;
							color: #FFF;
							display: block;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.publisher_item {
							padding: 0 10px;
							color: #FFF;
							display: block;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.like_item {
							padding: 0 10px;
							color: #FFF;
							display: block;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.collect_item {
							padding: 0 10px;
							color: #FFF;
							display: block;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.view_item {
							padding: 0 10px;
							color: #FFF;
							display: block;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
					}
					.swiper-button-prev {
						background: rgba(0,0,0,.0);
						width: 48px;
						height: 68px;
					}
					.swiper-button-prev::after {
						color: #e61f4d;
						font-size: 18px;
					}
					.swiper-button-next {
						background: rgba(0,0,0,.0);
						width: 48px;
						height: 68px;
					}
								
					.swiper-button-next::after {
						color: #e61f4d;
						font-size: 18px;
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 0px;
				margin: 0px auto 0;
				top: 0;
				background: #6aac5a;
				display: none;
				width: 120px;
				line-height: 40px;
				justify-content: center;
				position: absolute;
				right: 7%;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					margin: 0 10px 0 0;
					color: #fff;
					display: none;
					width: auto;
					font-size: 18px;
					height: 7px;
				}
			}
		}
		.lists {
			padding: 30px 10% 40px;
			margin: 0 auto;
			background: #fff;
			width: 100%;
			position: relative;
			order: 1;
			.list_title_box {
				padding: 0 0 20px;
				margin: 20px auto;
				background: url(http://codegen.caihongy.cn/20251222/0a20f16d3d584f75b0b47a63e3efdab0.png) no-repeat bottom;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				.list_title {
					padding: 0;
					color: #000;
					background: none;
					display: block;
					width: 100%;
					font-size: 26px;
					line-height: 1.5;
					text-align: center;
					order: 2;
				}
				.list_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 2;
					text-align: center;
					order: 1;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -5px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list8 {
				padding: 10px 0;
				color: #fff;
				background: none;
				display: flex;
				width: 100%;
				font-size: 14px;
				justify-content: space-between;
				flex-wrap: wrap;
				height: auto;
				.list-body-left {
					display: flex;
					width: calc(50% - 10px);
					justify-content: space-between;
					flex-wrap: wrap;
					height: auto;
					.list-item1 {
						cursor: pointer;
						margin: 0;
						background: #136946;
						width: calc(50% - 10px);
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 350px;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							background: none;
							display: flex;
							width: 100%;
							align-items: center;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								font-weight: 500;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #FFC400;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						margin: 0;
						background: #136946;
						width: calc(50% - 10px);
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 350px;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							background: none;
							display: flex;
							width: 100%;
							align-items: center;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								font-weight: 500;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #FFC400;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item3 {
						cursor: pointer;
						margin:  0 0 20px;
						background: #136946;
						width: 100%;
						position: relative;
						height: auto;
						order: -1;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 350px;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							background: none;
							display: flex;
							width: 100%;
							align-items: center;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								font-weight: 500;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #FFC400;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
				.list-body-right {
					margin: 0;
					display: flex;
					width: calc(50% - 10px);
					flex-wrap: wrap;
					height: auto;
					order: -1;
					.list-item1 {
						cursor: pointer;
						margin: 0 0 20px;
						background: #136946;
						width: 100%;
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 350px;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							background: none;
							display: flex;
							width: 100%;
							align-items: center;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								font-weight: 500;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #FFC400;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						align-self: flex-end;
						background: #136946;
						width: 100%;
						position: relative;
						height: auto;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 350px;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							background: none;
							display: flex;
							width: 100%;
							align-items: center;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								font-weight: 500;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #FFC400;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 0px;
				margin: 0px auto;
				background: #FFC400;
				display: block;
				width: 120px;
				line-height: 40px;
				justify-content: center;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #136946;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: none;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
	}
</style>
