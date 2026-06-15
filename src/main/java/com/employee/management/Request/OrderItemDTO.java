package com.employee.management.Request;

import com.employee.management.Models.OrderStatus;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@RequiredArgsConstructor
public class OrderItemDTO {
    private Long id;
    private Long productid;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subtotal;
}
