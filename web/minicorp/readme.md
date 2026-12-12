# web/minicorp 目录 · ASP 网页端（B/S）

web/minicorp 目录 · ASP 网页端（B/S）

本目录保存分公司填报/审核/查询的 ASP 页面（约 100 个）与 6 个公共 INC 包含文件，
采用 VBScript + Oracle（连接串已脱敏）。命名体现录入→step2→提交/查询的三步流程。


## 文件清单

| 文件 | 涉及系统 | 功能描述 | 建立时间 | 建立者 | 修改者 |
|---|---|---|---|---|---|
| Global.inc | ASP 网页端（B/S） | ASP 全局脚本：Application_OnStart 启动消息 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| back.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| backgd.jpg | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| colormov.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| email.htm | ASP 网页端（B/S） | 邮件 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| end.htm | ASP 网页端（B/S） | 结束操作 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 脱敏 |
| equip_allot.asp | ASP 网页端（B/S） | 设备调拨 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_allot_step2.asp | ASP 网页端（B/S） | 设备调拨 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_app.asp | ASP 网页端（B/S） | 设备申领填报与修改 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_app_bool.asp | ASP 网页端（B/S） | 设备申领填报与修改 — 布尔判断/校验页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_app_step2.asp | ASP 网页端（B/S） | 设备申领填报与修改 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_can.asp | ASP 网页端（B/S） | 设备撤单/取消申请 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_can_bool.asp | ASP 网页端（B/S） | 设备撤单/取消申请 — 布尔判断/校验页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_can_step2.asp | ASP 网页端（B/S） | 设备撤单/取消申请 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_canhelp.asp | ASP 网页端（B/S） | 撤单帮助 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_canhelp_step2.asp | ASP 网页端（B/S） | 撤单帮助 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_chng.asp | ASP 网页端（B/S） | 设备变动 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_chng_step2.asp | ASP 网页端（B/S） | 设备变动 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_chng_step2_bak.asp | ASP 网页端（B/S） | 设备变动 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_chng_step3.asp | ASP 网页端（B/S） | 设备变动 — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_projbill.asp | ASP 网页端（B/S） | 项目单 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_projbillself.asp | ASP 网页端（B/S） | 项目单 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_projbillself_step2.asp | ASP 网页端（B/S） | 项目单 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_repare.asp | ASP 网页端（B/S） | 维修申请 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_repare_step2.asp | ASP 网页端（B/S） | 维修申请 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_repare_step3.asp | ASP 网页端（B/S） | 维修申请 — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_reparemdle.asp | ASP 网页端（B/S） | 维修模块 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_reparemdle_step2.asp | ASP 网页端（B/S） | 维修模块 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_reparemdle_step3.asp | ASP 网页端（B/S） | 维修模块 — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_repeal.asp | ASP 网页端（B/S） | 撤销申请 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_repeal_step2.asp | ASP 网页端（B/S） | 撤销申请 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| equip_scrap.asp | ASP 网页端（B/S） | 设备报废 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| error_resume.inc | ASP 网页端（B/S） | VBScript：On Error Resume Next、脚本超时设置 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| hird.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| hua.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| i_house.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| introduce.asp | ASP 网页端（B/S） | 登录后首页 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| login.asp | ASP 网页端（B/S） | 登录与公司选择 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权（SQL 拼接缺陷按保真保留） |
| login1.asp | ASP 网页端（B/S） | 登录与公司选择 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| login1.htm | ASP 网页端（B/S） | 登录与公司选择 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| logo1.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| logo2.gif | ASP 网页端（B/S） | 网页界面图片素材 | 2000 | China Motion 开发部 | 未记录 |
| modify_equip_app.asp | ASP 网页端（B/S） | 修改申领/撤单 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| modify_equip_app_step2.asp | ASP 网页端（B/S） | 修改申领/撤单 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| modify_equip_can.asp | ASP 网页端（B/S） | 修改申领/撤单 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| modify_equip_can_step2.asp | ASP 网页端（B/S） | 修改申领/撤单 — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| modify_pwd.asp | ASP 网页端（B/S） | 密码修改 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| modify_replace.asp | ASP 网页端（B/S） | ASP 业务页面：modify_replace（录入/主页面） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| no_sign.asp | ASP 网页端（B/S） | 无签核提示 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| notify.asp | ASP 网页端（B/S） | 通知/意见反馈 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 脱敏 |
| page_header.inc | ASP 网页端（B/S） | 页面头：包含 error_resume/utilities/styles 公共包含文件 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| page_tailer.inc | ASP 网页端（B/S） | 页面尾：通用页脚图片与结束标记 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_canlist.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 列表查询 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_canlist_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_canlist_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_other_online.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_step3.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_step4.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_step5.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_company_storage_step6.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_allot.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_app.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_can.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_chng.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_projbill.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_projbill_start.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_projbill_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_projbillself.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_repare.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_reparemdle.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_repeal.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_repeal_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_equip_scrap.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inbill.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inbill_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inbill_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inlist.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 列表查询 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inlist_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_inlist_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outbill.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outbill_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outbill_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outlist.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 列表查询 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outlist_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_outlist_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_projlist.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 列表查询 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_projlist_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_projlist_temp.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 临时/中间页 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_storage.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| query_storage_step2.asp | ASP 网页端（B/S） | 查询（申领/变动/调拨/维修/报废/入库单/出库单/清单/库存） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| readme.md | ASP 网页端（B/S） | 网页资源（.md） | 2000 | China Motion 开发部 | 未记录 |
| sign_equip_allot.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_allot_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_app.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_app_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_can.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_can_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_can_stepbak.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_chng.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbill.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbill_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbill_step3.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbillself.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbillself_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_projbillself_step3.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_repare.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_repare_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_reparemdle.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_reparemdle_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_repeal.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_repeal_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_scrap.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_scrap_step2.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第二步（提交/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| sign_equip_scrap_step3.asp | ASP 网页端（B/S） | 分公司签核（申领/变动/调拨/报废/项目单） — 第三步（结果/确认） | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| styles.inc | ASP 网页端（B/S） | 公共样式：字体大小/名称等 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| submit.htm | ASP 网页端（B/S） | 提交 — 录入/主页面 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
| utilities.inc | ASP 网页端（B/S） | 公共函数库：工具函数与字符串处理 | 2000 | China Motion 开发部 | 2026-12-12 版权 |
