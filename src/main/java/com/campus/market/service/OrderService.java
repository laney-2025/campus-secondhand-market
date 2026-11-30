package com.campus.market.service;

import com.campus.market.dao.GoodsDao;
import com.campus.market.dao.OrderDao;
import com.campus.market.entity.Goods;
import com.campus.market.entity.Order;
import com.campus.market.util.BizException;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class OrderService {
    private GoodsDao goodsDao = new GoodsDao();
    private OrderDao orderDao = new OrderDao();

    public void placeOrder(Long buyerId, Long goodsId) {
        try {
            Goods g = goodsDao.findById(goodsId);
            if (g == null) throw new BizException("商品不存在");
            if (g.getSellerId().equals(buyerId))
                throw new BizException("不能购买自己发布的商品");
            if ("SOLD".equals(g.getStatus()))
                throw new BizException("该商品已售出");
            if (g.getPrice() == null || g.getPrice().compareTo(BigDecimal.ZERO) <= 0)
                throw new BizException("商品价格异常");
            orderDao.insert(buyerId, goodsId, g.getPrice());
            goodsDao.updateStatus(goodsId, "SOLD");
        } catch (SQLException e) {
            throw new RuntimeException("下单失败", e);
        }
    }

    public List<Order> findMyOrders(Long buyerId) {
        try {
            return orderDao.findByBuyer(buyerId);
        } catch (SQLException e) {
            throw new RuntimeException("查询订单失败", e);
        }
    }
}
