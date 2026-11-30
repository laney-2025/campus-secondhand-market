<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.campus.market.util.DBUtil" %>
<%@ page import="java.sql.Connection" %>
<%
    boolean dbOk;
    try (Connection c = DBUtil.getConnection()) {
        dbOk = c != null && !c.isClosed();
    } catch (Exception e) {
        dbOk = false;
    }
    response.setStatus(dbOk ? 200 : 503);
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Health Check</title></head>
<body>
<h3>Campus Market Health Check</h3>
<p>Application: UP (JavaEE8 / Tomcat9)</p>
<p>Database: <%= dbOk ? "UP" : "DOWN" %></p>
</body>
</html>
