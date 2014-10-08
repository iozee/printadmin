package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface OrderService extends CrudService<Order>, LazyViewService<Order> {
  List<Order> getOrdersByClient(Client client);

  OrderStatus getStatusByName(String name);

  OrderStatus getStatusByCode(String code);

  List<OrderStatus> getAllStatuses();

  Order getFirstOrder();

  Order getOrderById(int orderId);

  int getOrdersCountByCode(String code);

  String getNewOrderId();

  List<Material> getAllMaterials();

  Material getMaterialByName(String name);

  Order create(Order order, Map<OrderItem, OrderDataAggregator> aggregator) throws Exception;
}
