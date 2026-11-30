<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>商品列表 - 校园二手交易平台</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; margin: 0; background: #f7fafc; color: #2d3748; }
        header { background: #2c5282; color: #fff; padding: 14px 30px; display: flex; justify-content: space-between; align-items: center; }
        header a { color: #fff; margin-left: 16px; text-decoration: none; }
        .wrap { max-width: 1000px; margin: 24px auto; padding: 0 20px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { border: 1px solid #e2e8f0; padding: 10px 12px; text-align: left; }
        th { background: #edf2f7; }
        .sold { color: #e53e3e; font-weight: bold; }
        .sale { color: #38a169; font-weight: bold; }
        .btn { padding: 6px 12px; background: #3182ce; color: #fff; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; display: inline-block; }
        .filter { margin: 16px 0; }
        .filter a { margin-right: 12px; text-decoration: none; color: #3182ce; }
        .err { color: #e53e3e; background: #fff5f5; padding: 10px; border-left: 3px solid #e53e3e; }
        form.add { background: #fff; padding: 16px; margin-top: 20px; border: 1px solid #e2e8f0; }
        form.add input, form.add select { padding: 7px; margin-right: 8px; border: 1px solid #cbd5e0; }
    </style>
</head>
<body>
<header>
    <span>校园二手交易平台管理</span>
    <span>
        欢迎你，${sessionScope.loginUser.username}
        <a href="${pageContext.request.contextPath}/OrderServlet?action=my">我的订单</a>
        <a href="${pageContext.request.contextPath}/LogoutServlet">注销</a>
    </span>
</header>
<div class="wrap">
    <c:if test="${not empty error}">
        <p class="err">${error}</p>
    </c:if>

    <div class="filter">
        分类筛选：
        <a href="${pageContext.request.contextPath}/GoodsServlet">全部</a>
        <a href="${pageContext.request.contextPath}/GoodsServlet?category=教材">教材</a>
        <a href="${pageContext.request.contextPath}/GoodsServlet?category=数码">数码</a>
        <a href="${pageContext.request.contextPath}/GoodsServlet?category=生活用品">生活用品</a>
    </div>

    <table>
        <tr>
            <th>编号</th><th>商品名称</th><th>价格</th><th>分类</th>
            <th>发布者</th><th>状态</th><th>操作</th>
        </tr>
        <c:forEach var="g" items="${list}" varStatus="s">
            <tr>
                <td>${s.index + 1}</td>
                <td>${g.name}</td>
                <td>￥${g.price}</td>
                <td>${g.category}</td>
                <td>${g.sellerId == sessionScope.loginUser.id ? '我' : g.sellerId}</td>
                <td class="${g.status == 'SOLD' ? 'sold' : 'sale'}">${g.statusText}</td>
                <td>
                    <c:if test="${g.status == 'ON_SALE'}">
                        <form action="${pageContext.request.contextPath}/OrderServlet" method="post" style="display:inline">
                            <input type="hidden" name="goodsId" value="${g.id}">
                            <button class="btn" type="submit">购买</button>
                        </form>
                    </c:if>
                    <c:if test="${g.status == 'SOLD'}">不可购买</c:if>
                </td>
            </tr>
        </c:forEach>
    </table>

    <form class="add" action="${pageContext.request.contextPath}/GoodsServlet" method="post">
        <strong>发布新商品：</strong><br><br>
        名称 <input type="text" name="name" required>
        价格 <input type="text" name="price" placeholder="如 25.00" required>
        分类 <select name="category">
                <option>教材</option><option>数码</option><option>生活用品</option>
             </select>
        描述 <input type="text" name="description">
        <button class="btn" type="submit">发布</button>
    </form>
</div>
</body>
</html>
