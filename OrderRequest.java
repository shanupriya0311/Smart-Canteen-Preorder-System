package com.example.orderservice.dto;

import java.util.List;
import com.example.orderservice.entity.OrderItem;

public class OrderRequest {
    private Long userId;
    private List<OrderItem> items;
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public List<OrderItem> getItems() {
		return items;
	}
	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

}
