package com.campus.market.web;

import com.campus.market.entity.Goods;
import com.campus.market.entity.User;
import com.campus.market.service.GoodsService;
import com.campus.market.util.BizException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/GoodsServlet")
public class GoodsServlet extends HttpServlet {
    private GoodsService goodsService = new GoodsService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String category = req.getParameter("category");
        List<Goods> list;
        if (category == null || category.trim().isEmpty() || "全部".equals(category)) {
            list = goodsService.findAll();
        } else {
            list = goodsService.findByCategory(category);
        }
        req.setAttribute("list", list);
        req.setAttribute("category", category);
        req.getRequestDispatcher("/goods_list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User loginUser = (User) req.getSession().getAttribute("loginUser");
        Goods g = new Goods();
        g.setName(req.getParameter("name"));
        g.setCategory(req.getParameter("category"));
        g.setDescription(req.getParameter("description"));
        try {
            String price = req.getParameter("price");
            g.setPrice(new BigDecimal(price));
            g.setSellerId(loginUser.getId());
            goodsService.addGoods(g);
            resp.sendRedirect(req.getContextPath() + "/GoodsServlet");
        } catch (BizException e) {
            req.setAttribute("error", e.getMessage());
            doGet(req, resp);
        } catch (NumberFormatException e) {
            req.setAttribute("error", "价格格式不正确");
            doGet(req, resp);
        }
    }
}
