package com.campus.market.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("[HelloServlet] init() 被调用");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("[HelloServlet] service() 被调用");
        super.service(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) name = "同学";

        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();
        String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        out.println("<h2>校园二手交易平台 · Servlet 基础验证</h2>");
        out.println("<p>你好，" + name + "！服务器时间：" + now + "</p>");
        out.println("<p>自定义信息：JavaEE8 + Tomcat9 技术基线正常。</p>");
    }

    @Override
    public void destroy() {
        System.out.println("[HelloServlet] destroy() 被调用");
    }
}
