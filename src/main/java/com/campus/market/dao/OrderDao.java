package com.campus.market.dao;

import com.campus.market.entity.Order;
import com.campus.market.util.DBUtil;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    public int insert(Long buyerId, Long goodsId, BigDecimal amount) throws SQLException {
        String sql = "INSERT INTO t_order(buyer_id, goods_id, amount) VALUES(?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, buyerId);
            ps.setLong(2, goodsId);
            ps.setBigDecimal(3, amount);
            return ps.executeUpdate();
        }
    }

    public List<Order> findByBuyer(Long buyerId) throws SQLException {
        String sql = "SELECT o.id, o.buyer_id, o.goods_id, o.amount, o.create_time, g.goods_name "
                   + "FROM t_order o JOIN t_goods g ON o.goods_id = g.id "
                   + "WHERE o.buyer_id = ? ORDER BY o.id DESC";
        List<Order> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, buyerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order o = new Order();
                    o.setId(rs.getLong("id"));
                    o.setBuyerId(rs.getLong("buyer_id"));
                    o.setGoodsId(rs.getLong("goods_id"));
                    o.setGoodsName(rs.getString("goods_name"));
                    o.setAmount(rs.getBigDecimal("amount"));
                    o.setCreateTime(rs.getTimestamp("create_time"));
                    list.add(o);
                }
            }
        }
        return list;
    }
}
