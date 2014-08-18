package ru.iozee.easprint.service;

import ru.iozee.easprint.model.Order;

/**
 * @author izerenev
 *         Date: 19.08.2014
 */
public class OrderIdGenerator {
  public static String getNewOrderId(Order order) {
    return String.valueOf(order.getId());
  }
}
