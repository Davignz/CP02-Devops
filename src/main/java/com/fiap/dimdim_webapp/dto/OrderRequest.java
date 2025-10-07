package com.fiap.dimdim_webapp.dto;

import java.math.BigDecimal;

public class OrderRequest {
    private Integer clientId;
    private String product;
    private Integer quantity;
    private BigDecimal price;

    public Integer getClientId() { return clientId; }
    public void setClientId(Integer clientId) { this.clientId = clientId; }

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}