package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface OrderItemService extends CrudService<OrderItem> {
  OrderItemStatus getStatusByCode(String code);

  List<OrderItemStatus> getAllStatuses();

  OrderItemStatus getStatusByName(String s);

  void setStatus(String status, OrderItem orderItem);

  OrderItem create(OrderItem orderItem, OrderDataAggregator orderDataAggregator);
}
