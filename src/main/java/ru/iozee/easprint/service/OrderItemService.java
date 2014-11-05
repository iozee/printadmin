package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface OrderItemService extends CrudService<OrderItem> {

  List<OrderItemStatus> getAllStatuses();

  OrderItemStatus getItemStatusById(int id);

  void setStatus(OrderItemStatusEnum status, OrderItem orderItem);

  OrderItem create(OrderItem orderItem, OrderDataAggregator orderDataAggregator);
}
