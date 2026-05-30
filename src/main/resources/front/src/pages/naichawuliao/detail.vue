<template>
	<div>
		<div class="breadcrumb-preview">
			<el-breadcrumb :separator="'-'">
				<el-breadcrumb-item class="item1" to="/"><a>首页</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item2" v-for="(item, index) in breadcrumbItem" :key="index" :to="'/index/naichawuliao?centerType=' + (centerType?'1':'0')"><a>{{item.name}}</a></el-breadcrumb-item>
				<el-breadcrumb-item class="item3"><a href="javascript:void(0);">详情</a></el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<div class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-fanhui12"></span>
				<span class="text">返回</span>
			</el-button>
		</div>
		<div class="detail-preview">
			<div class="attr">
				<div class="info">
					<div class="title-item">
						<div class="detail-title">
							{{detail.wuliaomingcheng}}
						</div>
					</div>
					<div class="item">
						<div class="lable">物料编号</div>
						<div class="text "  >{{detail.wuliaobianhao}}</div>
					</div>
					<div class="item">
						<div class="lable">物料分类</div>
						<div class="text "  >{{detail.wuliaofenlei}}</div>
					</div>
					<div class="item">
						<div class="lable">存放位置</div>
						<div class="text "  >{{detail.cunfangweizhi}}</div>
					</div>
					<div class="item">
						<div class="lable">售价</div>
						<div class="text "  >{{detail.shoujia}}</div>
					</div>
					<div class="item">
						<div class="lable">供应商</div>
						<div class="text "  >{{detail.gongyingshang}}</div>
					</div>
					<div class="item">
						<div class="lable">成本</div>
						<div class="text "  >{{detail.chengben}}</div>
					</div>
					<div class="item">
						<div class="lable">数量</div>
						<div class="text "  >{{detail.shuliang}}</div>
					</div>
					<div class="btn_box">
						<el-button class="editBtn" v-if="btnAuth('naichawuliao','修改')" @click="editClick">修改</el-button>
						<el-button class="delBtn" v-if="btnAuth('naichawuliao','删除')" @click="delClick">删除</el-button>
						<el-button class="reserveBtn" 
							v-if="btnAuth('naichawuliao','入库')" 
							@click="onAcross('rukuwuliao','','','','')" type="warning">
							入库
						</el-button>
						<el-button class="reserveBtn" 
							v-if="btnAuth('naichawuliao','出库')" 
							@click="onAcross('chukuwuliao','','','','')" type="warning">
							出库
						</el-button>
						<el-button class="reserveBtn" 
							v-if="btnAuth('naichawuliao','盘点')" 
							@click="onAcross('pandianxinxi','','','','')" type="warning">
							盘点
						</el-button>
						<el-button class="editBtn" @click="allchapterClick()" type="warning" v-if="btnAuth('naichawuliao','章节管理')">章节管理</el-button>
					</div>
				</div>
			</div>
		
			<div class="swiper3" v-if="detailBanner.length">
				<div class="big">
					<img id="big" :src="swiperBigUrl" class="image">
				</div>
				<div class="samll">
					<div class="swiper3-small-item" v-for="item in detailBanner" :key="item.id">
						<img v-if="item.substr(0,4)=='http'" :src="item" @click="swiperClick3(item)" class="image">
						<img v-else :src="baseUrl + item" @click="swiperClick3(baseUrl + item)" class="image">
					</div>
				</div>
			</div>



			<el-tabs class="detail-tabs" v-model="activeName" type="border-card" v-if="tabsNum>0" >
				<el-tab-pane label="物料详情" name="1">
					<div class="ql-snow ql-editor" v-html="detail.wuliaoxiangqing"></div>
				</el-tab-pane>
			</el-tabs>

		</div>
	</div>
</template>

<script>
	import axios from 'axios'
	import Swiper from "swiper";
	export default {
		//数据集合
		data() {
			return {
				tablename: 'naichawuliao',
				baseUrl: '',
				breadcrumbItem: [
					{
						name: '奶茶物料'
					}
				],
				title: '',
				detailBanner: [],
				userid: Number(localStorage.getItem('frontUserid')),
				id: 0,
				detail: {},
				tabsNum: 1,
				activeName: '1',
				buynumber: 1,
				centerType: false,
				storeupType: false,
				swiperBigUrl: null,
			}
		},
		created() {
			if(this.$route.query.centerType&&this.$route.query.centerType!=0) {
				this.centerType = true
			}
			if(this.$route.query.storeupType&&this.$route.query.storeupType!=0) {
				this.storeupType = true
			}
			
			this.init();
		},
		mounted() {
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperClick3(src) {
				this.swiperBigUrl = src
			},
			init() {
				this.id = this.$route.query.id
				this.baseUrl = this.$config.baseUrl;
				this.$http.get(this.tablename + '/detail/'  + this.id, {}).then(async res => {
					if (res.data.code == 0) {
						this.detail = res.data.data;
						this.title = this.detail.wuliaomingcheng;
						this.$forceUpdate();
						if(localStorage.getItem('frontToken')){
						}

					}
					if (this.detailBanner.length) {
						if (this.detailBanner[0].substr(0,4)=='http') {
							this.swiperBigUrl = this.detailBanner[0]
						} else {
							this.swiperBigUrl = this.baseUrl + this.detailBanner[0]
						}
					}
				});
			},
			async onAcross(acrossTable,crossOptAudit,crossOptPay,statusColumnName,tips,statusColumnValue,type=1){
				localStorage.setItem('crossTable',`naichawuliao`);
				localStorage.setItem('crossObj', JSON.stringify(this.detail));
				localStorage.setItem('statusColumnName',statusColumnName);
				localStorage.setItem('statusColumnValue',statusColumnValue);
				localStorage.setItem('tips',tips);
				if(statusColumnName!=''&&!statusColumnName.startsWith("[")) {
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o==statusColumnName && obj[o]==statusColumnValue){
							this.$message({
								type: 'error',
								message: tips,
								duration: 1500
							});
							return
						}
					}
				}
				this.$router.push({path: '/index/' + acrossTable + 'Add', query: {type: 'cross'}});
			},
			curChange(page) {
				this.getDiscussList(page);
			},
			prevClick(page) {
				this.getDiscussList(page);
			},
			nextClick(page) {
				this.getDiscussList(page);
			},
			sizeChange(size){
				this.pageSize = size
				this.getDiscussList(1);
			},
			// 返回按钮
			backClick(){
				if(this.storeupType){
					history.back()
				}else{
					let params = {}
					if(this.centerType){
						params.centerType = 1
					}
					this.$router.push({path: '/index/naichawuliao', query: params});
				}
			},
			// 下载
			download(file ){
				if(!file) {
					this.$message({
						type: 'error',
						message: '文件不存在',
						duration: 1500,
					});
					return;
				}
				let arr = file.replace(new RegExp('upload/', "g"), "")
				axios.get(this.baseUrl + 'file/download?fileName=' + arr, {
					headers: {
						token: localStorage.getItem("frontToken")
					},
					responseType: "blob"
				}).then(({
					data
				}) => {
					const binaryData = [];
					binaryData.push(data);
					const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
						type: 'application/pdf;chartset=UTF-8'
					}))
					const a = document.createElement('a')
					a.href = objectUrl
					a.download = arr
					// a.click()
					// 下面这个写法兼容火狐
					a.dispatchEvent(new MouseEvent('click', {
						bubbles: true,
						cancelable: true,
						view: window
					}))
					window.URL.revokeObjectURL(data)
				},err=>{
					axios.get((location.href.split(this.$config.name).length>1 ? location.href.split(this.$config.name)[0] :'') + this.$config.name + 'file/download?fileName=' + arr, {
						headers: {
							token: localStorage.getItem("frontToken")
						},
						responseType: "blob"
					}).then(({
						data
					}) => {
						const binaryData = [];
						binaryData.push(data);
						const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
							type: 'application/pdf;chartset=UTF-8'
						}))
						const a = document.createElement('a')
						a.href = objectUrl
						a.download = arr
						// a.click()
						// 下面这个写法兼容火狐
						a.dispatchEvent(new MouseEvent('click', {
							bubbles: true,
							cancelable: true,
							view: window
						}))
						window.URL.revokeObjectURL(data)
					})
				})
			},


			// 权限判断
			btnAuth(tableName,key){
				if(this.centerType){
					return this.isBackAuth(tableName,key)
				}else{
					return this.isAuth(tableName,key)
				}
			},
			// 修改
			editClick(){
				this.$router.push(`/index/naichawuliaoAdd?type=edit&&id=${this.detail.id}`);
			},
			// 删除
			async delClick(){
				await this.$confirm('是否删除此奶茶物料？') .then(_ => {
					this.$http.post('naichawuliao/delete', [this.detail.id]).then(async res => {
						if (res.data.code == 0) {
							this.$message({
								type: 'success',
								message: '删除成功!',
								duration: 1500,
								onClose: () => {
									history.back()
								}
							});
						}
					});
				}).catch(_ => {});
			},
			allchapterClick (){
				let params = {
					refid: this.detail.id
				}
				if(this.centerType){
					params.centerType = 1
				}
				this.$router.push({path: '/index/chapternaichawuliao', query: params});
			},
			// 获取uuid
			getUUID() {
				return new Date().getTime();
			},
		},
		components: {
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.detail-preview {
		padding: 0 10%;
		margin: 10px auto;
		background: #FFF;
		display: flex;
		width: 100%;
		position: relative;
		flex-wrap: wrap;
		.attr {
			padding: 0px;
			margin: 0  20px 0;
			flex: 1;
			background: none;
			display: flex;
			min-height: 700px;
			position: relative;
			order: 2;
			.info {
				border-radius: 8px;
				padding: 10px;
				margin: 0;
				background: none;
				flex: 1;
				.title-item {
					border-radius: 4px;
					padding: 10px;
					margin: 0 0 0px 0;
					background: none;
					display: flex;
					border-color: #ff6f3d30;
					border-width: 0 0 0px;
					justify-content: space-between;
					align-items: center;
					border-style: solid;
					.detail-title {
						padding: 0;
						color: #333333;
						font-weight: 600;
						font-size: 24px;
						border-color: #009899;
						border-width: 0 0 0 0px;
						line-height: 1;
						border-style: solid;
					}
				}
				.item {
					padding: 5px 10px;
					margin: 0 0 0px 0;
					background: none;
					display: flex;
					border-color: #ff6f3d30;
					border-width: 0 0 0px;
					justify-content: spaceBetween;
					border-style: solid;
					.lable {
						padding: 0 10px 0 0;
						color: #333;
						white-space: nowrap;
						font-weight: 500;
						width: auto;
						font-size: 16px;
						line-height: 24px;
						text-align: right;
						height: auto;
					}
					.count-down {
						padding: 0 10px;
						color: #000000;
						word-break: break-all;
						flex: 1;
						font-weight: bold;
						font-size: 15px;
						line-height: 24px;
						height: auto;
					}
					.text {
						padding: 0 10px;
						color: #000000;
						word-break: break-all;
						flex: 1;
						font-weight: bold;
						font-size: 15px;
						line-height: 24px;
						height: auto;
					}
					.bold {
						font-weight: bold;
					}
					.link {
						cursor: pointer;
						text-decoration: underline;
					}
				}
				.item-price {
					.lable {
					}
					.text {
					}
				}
				.btn_box {
					padding: 10px 0;
					display: flex;
					flex-wrap: wrap;
				}
				.editBtn {
					border: 1px solid #136946;
					cursor: pointer;
					padding: 0 10px;
					margin: 0 0 0 10px;
					color: #136946;
					font-size: 14px;
					line-height: 40px;
					border-radius: 20px;
					outline: none;
					background: none;
					width: auto;
					min-width: 80px;
					height: 40px;
				}
				.editBtn:hover {
					opacity: 0.7;
				}
				.delBtn {
					border: 1px solid #136946;
					cursor: pointer;
					padding: 0 10px;
					margin: 0 0 0 10px;
					color: #136946;
					font-size: 14px;
					line-height: 40px;
					border-radius: 20px;
					outline: none;
					background: none;
					width: auto;
					min-width: 80px;
					height: 40px;
				}
				.delBtn:hover {
					opacity: 0.7;
				}
			}
		}
		.swiper3 {
			margin: 0 20px 0 ;
			display: flex;
			width: 50%;
			height: 600px;
			order: 1;
			.big {
				border: 0px solid red;
				margin: 0 0 20px;
				background: #fff;
				width: 70%;
				position: relative;
				height: 100%;
				order: -1;
				img {
					box-shadow: 0 1px 8px rgba(0,0,0,.3);
					z-index: 1;
					top: 5px;
					left: 10px;
					object-fit: cover;
					display: block;
					width: 100%;
					position: absolute;
					height: 100%;
				}
			}
			.samll {
				padding: 0 5px;
				flex-direction: column;
				background: #fff;
				display: flex;
				gap: 10px;
				width: 30%;
				height: 100%;
				order: -1;
				.swiper3-small-item {
					border: 0px solid red;
					margin: 0 5px;
					flex: 1;
					background: #fff;
					position: relative;
					height: 100%;
					img {
						box-shadow: 0 1px 8px rgba(0,0,0,.2);
						z-index: 1;
						top: 5px;
						left: 5px;
						object-fit: cover;
						display: block;
						width: 100%;
						position: absolute;
						height: 100%;
					}
				}
			}
		}
		.detail-tabs {
			border: 0px solid #DCDFE6;
			box-shadow: none;
			padding: 0;
			margin: 20px auto;
			background: none;
			width: 100%;
			order: 5;
			& /deep/ .el-tabs__header .el-tabs__nav-wrap {
				margin-bottom: 0;
			}
			/deep/ .el-tabs__header {
				padding: 8px 20px;
				background: #FFF;
				display: flex;
				width: 100%;
				border-color: #ddd;
				border-width: 0 0 0px;
				line-height: 1.5;
				justify-content: center;
				border-style: solid;
				text-align: center;
			}
			
			/deep/ .el-tabs__header .el-tabs__item {
				border: 0;
				padding: 5px 20px;
				margin: 0 10px 0 0;
				color: #000;
				font-weight: 500;
				display: inline-block;
				font-size: 18px;
				border-color: #ff6f3c;
				line-height: 40px;
				border-radius: 0px;
				border-width: 0 0 0px;
				position: relative;
				border-style: solid;
				list-style: none;
				height: 40px;
			}
			
			/deep/ .el-tabs__header .el-tabs__item:hover {
				color: #136946;
				background: url(http://codegen.caihongy.cn/20251222/139a7153577e433ca1245c0671c3aaed.png) no-repeat bottom center /100%;
				border-color: #fff;
			}
			
			/deep/ .el-tabs__header .el-tabs__item.is-active {
				border-radius: 0px;
				padding: 5px 20px;
				margin: 0 10px 0 0;
				color: #136946;
				background: url(http://codegen.caihongy.cn/20251222/139a7153577e433ca1245c0671c3aaed.png) no-repeat bottom center /100%;
				font-size: 18px;
				border-color: #fff;
				border-width: 0 0 0px;
				border-style: solid;
			}
			
			/deep/ .el-tabs__content {
				padding: 15px 5px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 16px;
			}
		}
	}
</style>
