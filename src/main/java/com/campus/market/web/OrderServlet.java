package com.campus.market.web;

import com.campus.market.entity.Order;
import com.campus.market.entity.User;
import com.campus.market.service.OrderService;
import com.campus.market.util.BizException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    private OrderService orderService = new OrderService();

    // 下单
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        try {
            Long goodsId = Long.valueOf(req.getParameter("goodsId"));
            orderService.placeOrder(user.getId(), goodsId);
            resp.sendRedirect(req.getContextPath() + "/OrderServlet?action=my");
        } catch (BizException e) {
            req.setAttribute("error", e.getMessage());
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().println("<h3>下单失败：" + e.getMessage()
                    + "</h3><a href='javascript:history.back()'>返回</a>");
        } catch (NumberFormatException e) {
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().println("<h3>参数错误</h3>");
        }
    }

    // 我的订单
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        List<Order> orders = orderService.findMyOrders(user.getId());
        req.setAttribute("orders", orders);
        req.getRequestDispatcher("/my_orders.jsp").forward(req, resp);
    }
}
