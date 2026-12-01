# 校园二手交易平台管理（campus-market）

## 项目简介

面向高校学生的二手商品发布、浏览、搜索与在线交易管理平台。学生可注册登录、发布二手商品、按分类浏览搜索、下单购买，系统通过业务规则保证交易合理性（不能购买自己发布的商品、已售商品不可重复购买、价格必须大于 0）。

## 技术栈

- **JavaEE8**（`javax.servlet.*` / `javax.servlet.jsp.*` / `javax.servlet.http.*`）
- **Tomcat9**（严禁 Tomcat10+ / `jakarta.*`）
- **JDK 8/11**
- **Maven 3.8+**
- **MySQL 8.0**
- JSP + JSTL + EL + JDBC（原生分层，无框架）

## 核心功能

1. 用户登录 / 注销（HttpSession 会话管理）
2. 商品列表查询与按分类筛选
3. 发布新商品（Service 层业务校验）
4. 下单购买（业务规则校验 + 状态流转）
5. 我的订单查询
6. 健康检查页面 `/health.jsp`

## 项目分层结构

```
com.campus.market
 ├─ entity/      User、Goods、Order 实体
 ├─ dao/         UserDao、GoodsDao、OrderDao（JDBC + PreparedStatement）
 ├─ service/     UserService、GoodsService、OrderService（业务校验）
 ├─ web/         HelloServlet、LoginServlet、LogoutServlet、GoodsServlet、OrderServlet
 ├─ filter/      EncodingAndAuthFilter（编码 + 登录拦截）
 └─ util/        DBUtil（连接工具，支持环境变量覆盖）、BizException（业务异常）
```

## 本地开发启动方式

1. 安装 MySQL8，执行 `sql/init.sql` 初始化数据库
2. 根据 `config/application.properties.example` 修改 `src/main/resources/db.properties` 中的数据库密码
3. 执行 `mvn clean package` 构建 WAR
4. 将 `target/campus-market.war` 部署到本地 Tomcat9
5. 浏览器访问 `http://localhost:8080/campus-market/login.jsp`

测试账号：`seller` / `buyer`，登录口令见登录页提示或实验报告

## 部署方式

详见 [DEPLOY.md](DEPLOY.md)（Docker 容器化部署，可从零复现）。

## 配对部署验证

> 本项目已由黄楚航在 Windows / JDK8 / Tomcat9.0.116 / MySQL8.0.46 环境中独立部署成功。
>
> 证据：实验七图 7-1、图 7-2 与双向部署确认表；搭档仓库 https://github.com/HuangChuHang811/JiaXiao-System （issues 入口：https://github.com/HuangChuHang811/JiaXiao-System/issues ，当前无公开 issue；部署指南：https://github.com/HuangChuHang811/JiaXiao-System#详细部署指南）。

## AI 使用说明

实验一至三未使用 AI 编程助手；实验四起使用 AI 辅助（通义灵码 / DeepSeek），所有 AI 生成代码均经过"生成 → 审查 → 运行验证 → 记录冲突"流程，详见实验报告。


## 实验报告归档

李悦 24110741036 的 Java EE 及高级开发实验 1—8 终版已与本仓库源代码放在一起，目录：[reports/](reports/)。

- [实验1：环境搭建与 Servlet 基础](reports/李悦%2024110741036%20实验1.docx)
- [实验2：数据库与 JSP 列表](reports/李悦%2024110741036%20实验2.docx)
- [实验3：分层重构与过滤器](reports/李悦%2024110741036%20实验3.docx)
- [实验4：AI 辅助编程](reports/李悦%2024110741036%20实验4.docx)
- [实验5：Docker 容器化部署](reports/李悦%2024110741036%20实验5.docx)
- [实验6：搭档项目部署](reports/李悦%2024110741036%20实验6.docx)
- [实验7：双向部署与加固](reports/李悦%2024110741036%20实验7.docx)
- [实验8：总结与仓库检查](reports/李悦%2024110741036%20实验8.docx)

代码最终 commit 哈希见实验 8 报告；报告归档提交不计入代码 commit。
