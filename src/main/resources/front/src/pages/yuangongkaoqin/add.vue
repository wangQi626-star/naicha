




























<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="员工工号" prop="yuangonggonghao">
				<el-select  @change="yuangonggonghaoChange" v-model="ruleForm.yuangonggonghao" placeholder="请选择员工工号" :disabled="ro.yuangonggonghao" filterable>
					<el-option
						v-for="(item,index) in yuangonggonghaoOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="员工姓名" prop="yuangongxingming">
				<el-input v-model="ruleForm.yuangongxingming" 
					placeholder="员工姓名" clearable :readonly="ro.yuangongxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="职称" prop="zhicheng">
				<el-input v-model="ruleForm.zhicheng" 
					placeholder="职称" clearable :readonly="ro.zhicheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="出勤时间" prop="chuqinshijian">
				<el-input v-model="ruleForm.chuqinshijian" 
					placeholder="出勤时间" clearable :readonly="ro.chuqinshijian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="请假天数" prop="qingjiatianshu">
				<el-input v-model="ruleForm.qingjiatianshu" 
					placeholder="请假天数" clearable :readonly="ro.qingjiatianshu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="平时加班" prop="pingshijiaban">
				<el-input v-model="ruleForm.pingshijiaban" 
					placeholder="平时加班" clearable :readonly="ro.pingshijiaban"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="周末加班" prop="zhoumojiaban">
				<el-input v-model="ruleForm.zhoumojiaban" 
					placeholder="周末加班" clearable :readonly="ro.zhoumojiaban"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="节假日加班" prop="jiejiarijiaban">
				<el-input v-model="ruleForm.jiejiarijiaban" 
					placeholder="节假日加班" clearable :readonly="ro.jiejiarijiaban"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="迟到次数" prop="chidaocishu">
				<el-input v-model="ruleForm.chidaocishu" 
					placeholder="迟到次数" clearable :readonly="ro.chidaocishu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="早退次数" prop="zaotuicishu">
				<el-input v-model="ruleForm.zaotuicishu" 
					placeholder="早退次数" clearable :readonly="ro.zaotuicishu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="缺勤天数" prop="queqintianshu">
				<el-input v-model="ruleForm.queqintianshu" 
					placeholder="缺勤天数" clearable :readonly="ro.queqintianshu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="出差天数" prop="chuchatianshu">
				<el-input v-model="ruleForm.chuchatianshu" 
					placeholder="出差天数" clearable :readonly="ro.chuchatianshu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="登记时间" prop="dengjishijian">
				<el-date-picker
					:disabled="ro.dengjishijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.dengjishijian" 
					type="datetime"
					placeholder="登记时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="备注" prop="beizhu">
				<el-input
					type="textarea"
					:rows="8"
					:disabled="ro.beizhu"
					placeholder="备注"
					v-model="ruleForm.beizhu">
					</el-input>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit(null)">
					<span class="icon iconfont icon-xiugai13"></span>
					<span class="text">提交信息</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu7"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					yuangonggonghao : false,
					yuangongxingming : false,
					zhicheng : false,
					chuqinshijian : false,
					qingjiatianshu : false,
					pingshijiaban : false,
					zhoumojiaban : false,
					jiejiarijiaban : false,
					chidaocishu : false,
					zaotuicishu : false,
					queqintianshu : false,
					chuchatianshu : false,
					dengjishijian : false,
					beizhu : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					yuangonggonghao: '',
					yuangongxingming: '',
					zhicheng: '',
					chuqinshijian: '',
					qingjiatianshu: '',
					pingshijiaban: '',
					zhoumojiaban: '',
					jiejiarijiaban: '',
					chidaocishu: '',
					zaotuicishu: '',
					queqintianshu: '',
					chuchatianshu: '',
					dengjishijian: '',
					beizhu: '',
				},
				yuangonggonghaoOptions: [],

				rules: {
					yuangonggonghao: [
					],
					yuangongxingming: [
					],
					zhicheng: [
					],
					chuqinshijian: [
					],
					qingjiatianshu: [
					],
					pingshijiaban: [
					],
					zhoumojiaban: [
					],
					jiejiarijiaban: [
					],
					chidaocishu: [
					],
					zaotuicishu: [
					],
					queqintianshu: [
					],
					chuchatianshu: [
					],
					dengjishijian: [
					],
					beizhu: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.dengjishijian = this.getCurDateTime()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='yuangonggonghao'){
							this.ruleForm.yuangonggonghao = obj[o];
							this.ro.yuangonggonghao = true;
							continue;
						}
						if(o=='yuangongxingming'){
							this.ruleForm.yuangongxingming = obj[o];
							this.ro.yuangongxingming = true;
							continue;
						}
						if(o=='zhicheng'){
							this.ruleForm.zhicheng = obj[o];
							this.ro.zhicheng = true;
							continue;
						}
						if(o=='chuqinshijian'){
							this.ruleForm.chuqinshijian = obj[o];
							this.ro.chuqinshijian = true;
							continue;
						}
						if(o=='qingjiatianshu'){
							this.ruleForm.qingjiatianshu = obj[o];
							this.ro.qingjiatianshu = true;
							continue;
						}
						if(o=='pingshijiaban'){
							this.ruleForm.pingshijiaban = obj[o];
							this.ro.pingshijiaban = true;
							continue;
						}
						if(o=='zhoumojiaban'){
							this.ruleForm.zhoumojiaban = obj[o];
							this.ro.zhoumojiaban = true;
							continue;
						}
						if(o=='jiejiarijiaban'){
							this.ruleForm.jiejiarijiaban = obj[o];
							this.ro.jiejiarijiaban = true;
							continue;
						}
						if(o=='chidaocishu'){
							this.ruleForm.chidaocishu = obj[o];
							this.ro.chidaocishu = true;
							continue;
						}
						if(o=='zaotuicishu'){
							this.ruleForm.zaotuicishu = obj[o];
							this.ro.zaotuicishu = true;
							continue;
						}
						if(o=='queqintianshu'){
							this.ruleForm.queqintianshu = obj[o];
							this.ro.queqintianshu = true;
							continue;
						}
						if(o=='chuchatianshu'){
							this.ruleForm.chuchatianshu = obj[o];
							this.ro.chuchatianshu = true;
							continue;
						}
						if(o=='dengjishijian'){
							this.ruleForm.dengjishijian = obj[o];
							this.ro.dengjishijian = true;
							continue;
						}
						if(o=='beizhu'){
							this.ruleForm.beizhu = obj[o];
							this.ro.beizhu = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
					}
				});
				this.$http.get('option/yuangong/yuangonggonghao', {}).then(res => {
					if (res.data.code == 0) {
						this.yuangonggonghaoOptions = res.data.data;
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},
			// 下二随
			yuangonggonghaoChange () {
				this.$http.get('follow/yuangong/yuangonggonghao?columnValue=' + this.ruleForm.yuangonggonghao, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.yuangongxingming){
							this.ruleForm.yuangongxingming = res.data.data.yuangongxingming
						}
						if(res.data.data.zhicheng){
							this.ruleForm.zhicheng = res.data.data.zhicheng
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`yuangongkaoqin/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit(subMitType=null) {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`yuangongkaoqin/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 10% 40px;
		margin: 10px auto;
		background: #FFF;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 0px solid #eee;
			border-radius: 10px;
			padding: 40px 20% 20px 10%;
			background: none;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				border: 1px solid #707070;
				padding: 0;
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 0px 0 10px;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: left;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 0px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 0px solid #eee;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 0px solid #eee;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					background: none;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 0px solid #eee;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 0px solid #eee;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					background: none;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: none;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: none;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 0px solid #eee;
					background: none;
					border-width: 0px 0px 0;
				}
				.editor /deep/.ql-container {
					border: 0px solid #eee;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
					background: none;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 10px;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #136946;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 10px;
					color: #FFF;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #136946;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 20px;
					margin: 0 20px 0 0;
					outline: none;
					background: #136946;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
					}
					.text {
						color: rgba(255, 255, 255, 1);
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 0px solid #ff000020;
					cursor: pointer;
					padding: 0 15px 0 10px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 20px;
					outline: none;
					background: #136946;
					width: auto;
					min-width: 120px;
					height: 40px;
					.icon {
						color: #FFF;
						font-size: 18px;
					}
					.text {
						color: #FFF;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
