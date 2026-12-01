# DEPLOY.md —— 校园二手交易平台管理 部署指南

> 本文档面向"没有参与本开发的人"，照做即可复现部署。

## 1. 环境前提

### 本地构建环境
- JDK 8 或 JDK 11（`java -version` 验证）
- Maven 3.8+（`mvn -v` 验证）

### 服务器/部署环境（二选一）
- **Docker 方式（推荐）**：Docker 20.10+，docker-compose 1.29+；服务器安全组开放 8080 端口
- **本地 Tomcat 方式**：Tomcat9 + MySQL8 已安装

技术基线：JavaEE8（`javax.*`）+ Tomcat9 + MySQL8，不含 `jakarta.*`。

## 2. 构建命令

在项目根目录执行：

```bash
mvn clean package -DskipTests
```

产出：`target/campus-market.war`（约 XX KB）

## 3. 数据库初始化

### Docker 方式
MySQL 容器首次启动时会自动执行 `./sql/init.sql`（通过 compose 的 volumes 挂载），无需手动导入。
如需手动导入：

```bash
docker-compose up -d db
docker exec -i campus-mysql mysql -uroot -p${DB_PWD} campus_market < sql/init.sql
```

### 本地方式
```bash
mysql -uroot -p${DB_PWD} < sql/init.sql
```

## 4. 启动命令

### Docker 方式（推荐）
```bash
docker-compose up -d --build
```

等待约 30 秒（MySQL 初始化 + 健康检查 + 应用启动）。

### 本地 Tomcat 方式
把 `target/campus-market.war` 复制到 `$CATALINA_HOME/webapps/`，启动 Tomcat9。

## 5. 验证访问

浏览器打开：

```
http://<服务器IP>:8080/campus-market/login.jsp
```

- 测试账号：`seller` / `buyer`，登录口令见登录页提示或实验报告
- 健康检查：`http://<服务器IP>:8080/campus-market/health.jsp`
- 命令行验证：
```bash
curl -I http://<服务器IP>:8080/campus-market/login.jsp
# 预期：HTTP/1.1 200 OK
```

本地验证脚本：
```bash
bash scripts/verify-deploy.sh localhost 8080
```

## 6. 常见问题

1. **端口冲突**：若 8080 被占用，修改 `docker-compose.yml` 中 `app` 服务的 `"8080:8080"` 为 `"8081:8080"`，访问端口同步改为 8081。
2. **数据库连接失败 / Communications link failure**：确认 `DB_URL` 环境变量中主机名为服务名 `db` 而非 `localhost`（容器内 localhost 指向自身）；确认 db 容器 healthcheck 状态为 healthy。
3. **WAR 包未解压**：确认 `target/campus-market.war` 已构建；删除旧容器 `docker-compose down` 后重新 `up -d --build`。
4. **中文乱码**：确认 `Dockerfile` 中 `JAVA_OPTS=-Dfile.encoding=UTF-8` 生效；Filter 已统一设置 UTF-8。
5. **Tomcat 版本不对**：必须使用 Tomcat9；Tomcat10 使用 `jakarta.*` 命名空间，本项目为 `javax.*`，会报 ClassNotFoundException。
6. **上下文路径错误**：本项目访问路径为 `/campus-market/`，与 WAR 文件名一致。

## 7. 配置外置说明

数据库密码、端口、上下文路径均可通过环境变量覆盖，见 `config/application.properties.example`。
Docker 部署时在 `docker-compose.yml` 的 `environment` 段修改，无需改代码重新打包。
