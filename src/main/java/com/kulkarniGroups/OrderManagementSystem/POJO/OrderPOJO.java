package com.kulkarniGroups.OrderManagementSystem.POJO;

import com.kulkarniGroups.OrderManagementSystem.entity.OrderEntity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

    public class OrderPOJO
{
//     Created a POJO for an entity Order
//     Difference between POJO and entity is, entity use @Entity annotation whereas OrderPOJO class is plain old java object pojo.
//    This POJO layer will talk to Controller layer.

    // getters and setters
    @Setter
    @Getter
    private Long orderId;

    @Getter
    @Setter
    private String orderName;

    @Setter
    @Getter
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate orderDate;

    @Setter
    @Getter
    private Double orderPrice;

    @Setter
    @Getter
    private int orderQty;

    @Setter
    @Getter
    private String orderStatus;

    private List<OrderItemPOJO> orderItems;


}


