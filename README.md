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

测试账号：`seller` / `buyer`，密码 `123456`

## 部署方式

详见 [DEPLOY.md](DEPLOY.md)（Docker 容器化部署，可从零复现）。

## 配对部署验证

> 本项目已由【搭档姓名】在【搭档环境：OS/JDK/Tomcat9/MySQL8】中独立部署成功。
> 证据：见搭档仓库 `docs/peer-deploy-record.md` / issue 链接 / 截图。

（部署完成后请补充搭档姓名、环境与证据链接。）

## AI 使用说明

实验一至三未使用 AI 编程助手；实验四起使用 AI 辅助（通义灵码 / DeepSeek），所有 AI 生成代码均经过"生成 → 审查 → 运行验证 → 记录冲突"流程，详见实验报告。
