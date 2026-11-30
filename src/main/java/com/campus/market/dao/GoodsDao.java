package com.campus.market.dao;

import com.campus.market.entity.Goods;
import com.campus.market.util.DBUtil;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GoodsDao {

    public List<Goods> findAll() throws SQLException {
        String sql = "SELECT id, goods_name, price, category, description, seller_id, status, create_time "
                   + "FROM t_goods ORDER BY id DESC";
        List<Goods> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    public List<Goods> findByCategory(String category) throws SQLException {
        String sql = "SELECT id, goods_name, price, category, description, seller_id, status, create_time "
                   + "FROM t_goods WHERE category = ? ORDER BY id DESC";
        List<Goods> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public Goods findById(Long id) throws SQLException {
        String sql = "SELECT id, goods_name, price, category, description, seller_id, status, create_time "
                   + "FROM t_goods WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public int insert(Goods g) throws SQLException {
        String sql = "INSERT INTO t_goods(goods_name, price, category, description, seller_id, status) "
                   + "VALUES(?,?,?,?,?,'ON_SALE')";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, g.getName());
            ps.setBigDecimal(2, g.getPrice());
            ps.setString(3, g.getCategory());
            ps.setString(4, g.getDescription());
            ps.setLong(5, g.getSellerId());
            return ps.executeUpdate();
        }
    }

    public int updateStatus(Long id, String status) throws SQLException {
        String sql = "UPDATE t_goods SET status = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setLong(2, id);
            return ps.executeUpdate();
        }
    }

    private Goods map(ResultSet rs) throws SQLException {
        Goods g = new Goods();
        g.setId(rs.getLong("id"));
        g.setName(rs.getString("goods_name"));
        g.setPrice(rs.getBigDecimal("price"));
        g.setCategory(rs.getString("category"));
        g.setDescription(rs.getString("description"));
        g.setSellerId(rs.getLong("seller_id"));
        g.setStatus(rs.getString("status"));
        g.setCreateTime(rs.getTimestamp("create_time"));
        return g;
    }
}
