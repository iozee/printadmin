package ru.iozee.easprint.service.orders.utils;

import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.comparators.IdComparator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 21.08.2014
 */
public final class OrderUtils {

  private OrderUtils() {
  }

  public static void setOrderReadiness(Order order) {
    int readyOrderItems = 0;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (OrderItemStatusEnum.COMPLETE.toString().equals(orderItem.getStatus().getCode())) {
        readyOrderItems++;
      }
    }
    order.setReadiness((byte) ((double) readyOrderItems / order.getOrderItems().size() * 100));
  }

  public static void setOrderCost(Order order) {
    BigDecimal totalCost = BigDecimal.ZERO;
    for (OrderItem orderItem : order.getOrderItems()) {
      totalCost = totalCost.add(orderItem.getCost());
    }
    order.setCost(totalCost);
  }

  /**
   * Только для отображения списка позиций по порядку.
   */
  public static List<OrderItem> getSortedOrderItemList(Set<OrderItem> orderItems) {
    List<OrderItem> list = new ArrayList<OrderItem>(orderItems);
    Collections.sort(list, new IdComparator());
    return list;
  }

}
