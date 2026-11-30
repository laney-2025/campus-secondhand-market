package com.campus.market.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter(urlPatterns = "/*", dispatcherTypes = DispatcherType.REQUEST)
public class EncodingAndAuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String path = request.getRequestURI();
        String ctx = request.getContextPath();

        // 放行：登录页、登录请求、注销、静态资源、健康检查、hello 演示
        if (path.equals(ctx + "/login.jsp")
                || path.equals(ctx + "/LoginServlet")
                || path.equals(ctx + "/LogoutServlet")
                || path.equals(ctx + "/health.jsp")
                || path.equals(ctx + "/hello")
                || path.contains("/static/")) {
            chain.doFilter(req, resp);
            return;
        }

        if (request.getSession().getAttribute("loginUser") == null) {
            response.sendRedirect(ctx + "/login.jsp");
            return;
        }

        chain.doFilter(req, resp);
    }
}
