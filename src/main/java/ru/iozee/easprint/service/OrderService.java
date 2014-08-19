package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface OrderService extends CrudService<Order>, LazyViewService<Order> {
  List<Order> getOrdersByClient(Client client);

  OrderStatus getStatusByName(String name);

  OrderStatus getStatusByCode(String code);

  List<OrderStatus> getAllStatuses();

  Order setOrderReadiness(Order order);

  void changeOrderItemsCount(Order order, boolean isIncremented);

  void setOrderCost(Order order);

  Order getFirstOrder();

  Order getOrderById(int orderId);

  int getOrdersCountByCode(String code);

  String getNewOrderId();
}
