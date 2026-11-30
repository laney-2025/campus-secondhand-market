package com.campus.market.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Goods {
    private Long id;
    private String name;
    private BigDecimal price;
    private String category;
    private String description;
    private Long sellerId;
    private String status;       // ON_SALE / SOLD
    private Date createTime;

    public Goods() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getSellerId() { return sellerId; }
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public String getStatusText() {
        return "SOLD".equals(status) ? "已售" : "在售";
    }
}
