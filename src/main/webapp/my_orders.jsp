<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>我的订单 - 校园二手交易平台</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; margin: 0; background: #f7fafc; color: #2d3748; }
        header { background: #2c5282; color: #fff; padding: 14px 30px; display: flex; justify-content: space-between; }
        header a { color: #fff; text-decoration: none; margin-left: 16px; }
        .wrap { max-width: 900px; margin: 24px auto; padding: 0 20px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { border: 1px solid #e2e8f0; padding: 10px; text-align: left; }
        th { background: #edf2f7; }
        .back { display: inline-block; margin-top: 18px; color: #3182ce; text-decoration: none; }
    </style>
</head>
<body>
<header>
    <span>校园二手交易平台管理 - 我的订单</span>
    <span><a href="${pageContext.request.contextPath}/GoodsServlet">返回商品列表</a>
          <a href="${pageContext.request.contextPath}/LogoutServlet">注销</a></span>
</header>
<div class="wrap">
    <h2>我的订单</h2>
    <table>
        <tr><th>订单号</th><th>商品</th><th>金额</th><th>下单时间</th></tr>
        <c:forEach var="o" items="${orders}">
            <tr>
                <td>${o.id}</td>
                <td>${o.goodsName}</td>
                <td>￥${o.amount}</td>
                <td>${o.createTime}</td>
            </tr>
        </c:forEach>
    </table>
    <c:if test="${empty orders}">
        <p>暂无订单记录。</p>
    </c:if>
    <a class="back" href="${pageContext.request.contextPath}/GoodsServlet">← 返回商品列表</a>
</div>
</body>
</html>
