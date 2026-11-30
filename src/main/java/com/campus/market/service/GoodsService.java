package com.campus.market.service;

import com.campus.market.dao.GoodsDao;
import com.campus.market.entity.Goods;
import com.campus.market.util.BizException;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class GoodsService {
    private GoodsDao dao = new GoodsDao();

    public List<Goods> findAll() {
        try {
            return dao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("查询商品列表失败", e);
        }
    }

    public List<Goods> findByCategory(String category) {
        try {
            return dao.findByCategory(category);
        } catch (SQLException e) {
            throw new RuntimeException("按分类查询失败", e);
        }
    }

    public void addGoods(Goods g) {
        if (g.getName() == null || g.getName().trim().isEmpty()) {
            throw new BizException("商品名称不能为空");
        }
        if (g.getPrice() == null || g.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BizException("商品价格必须大于 0");
        }
        if (g.getCategory() == null || g.getCategory().trim().isEmpty()) {
            throw new BizException("商品分类不能为空");
        }
        try {
            dao.insert(g);
        } catch (SQLException e) {
            throw new RuntimeException("新增商品失败", e);
        }
    }
}
