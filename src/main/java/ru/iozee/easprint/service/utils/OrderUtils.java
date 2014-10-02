package ru.iozee.easprint.service.utils;

import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;

import java.math.BigDecimal;

/**
 * @author izerenev
 *         Date: 21.08.2014
 */
public class OrderUtils {
  public static Order setOrderReadiness(Order order) {
    int readyOrderItems = 0;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (EAPrintConsts.OrderItemStatusCode.COMPLETE.equals(orderItem.getStatus().getCode())) {
        readyOrderItems++;
      }
    }
    order.setReadiness((byte) ((double) readyOrderItems / order.getOrderItems().size() * 100));
    return order;
  }


  public static void setOrderCost(Order order) {
    BigDecimal totalCost = BigDecimal.ZERO;
    for (OrderItem orderItem : order.getOrderItems()) {
      totalCost = totalCost.add(orderItem.getCost());
    }
    order.setCost(totalCost);
  }
}
