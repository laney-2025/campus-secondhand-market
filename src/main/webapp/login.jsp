<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>登录 - 校园二手交易平台</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; background: #f4f7fb; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .card { background: #fff; padding: 32px 40px; border-radius: 10px; box-shadow: 0 2px 12px rgba(0,0,0,.1); width: 340px; }
        h2 { text-align: center; color: #2c5282; }
        label { display: block; margin-top: 14px; color: #444; }
        input[type=text], input[type=password] { width: 100%; padding: 9px; margin-top: 5px; box-sizing: border-box; border: 1px solid #cbd5e0; border-radius: 4px; }
        button { width: 100%; margin-top: 20px; padding: 10px; background: #3182ce; color: #fff; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; }
        .err { color: #e53e3e; text-align: center; }
        .tip { text-align: center; color: #718096; font-size: 13px; margin-top: 14px; }
    </style>
</head>
<body>
<div class="card">
    <h2>校园二手交易平台</h2>
    <c:if test="${not empty error}">
        <p class="err">${error}</p>
    </c:if>
    <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
        <label>用户名</label>
        <input type="text" name="username" value="buyer" required>
        <label>密码</label>
        <input type="password" name="password" value="123456" required>
        <button type="submit">登录</button>
    </form>
    <p class="tip">测试账号：seller / buyer，密码均为 123456</p>
</div>
</body>
</html>
