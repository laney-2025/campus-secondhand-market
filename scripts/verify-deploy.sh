#!/bin/bash
# 部署后自动验证脚本
set -e

HOST=${1:-localhost}
PORT=${2:-8080}
BASE="http://${HOST}:${PORT}/campus-market"

echo "=== 验证应用健康检查 ==="
curl -fsS "${BASE}/health.jsp" | grep -q "Application: UP" && echo "[OK] 应用 UP"
curl -fsS "${BASE}/health.jsp" | grep -q "Database: UP"   && echo "[OK] 数据库 UP"

echo "=== 验证登录页可访问 ==="
CODE=$(curl -s -o /dev/null -w "%{http_code}" "${BASE}/login.jsp")
echo "login.jsp HTTP ${CODE}"
[ "${CODE}" = "200" ] && echo "[OK] 登录页可访问"

echo "=== 全部验证通过 ==="
