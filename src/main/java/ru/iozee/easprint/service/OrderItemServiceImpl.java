package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.dao.OrderItemDao;
import ru.iozee.easprint.dao.OrderItemStatusDao;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.service.orders.builders.OrderDaoFactory;
import ru.iozee.easprint.service.orders.builders.OrderItemDaoWrapper;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.service.orders.utils.OrderUtils;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService, Serializable {

  @Autowired
  private OrderItemDao orderItemDao;

  @Autowired
  private OrderService orderService;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  @Autowired
  private OrderDaoFactory orderDaoFactory;

  @Override
  @Transactional(readOnly = true)
  public OrderItem getById(int id) {
    return orderItemDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrderItem> getAll() {
    return orderItemDao.getAll();
  }

  @Override
  public OrderItem create(OrderItem entity) {
    return orderItemDao.create(entity);
  }

  @Override
  public void create(OrderDataAggregator aggregator) throws Exception {
    aggregator.getOrderItem().setStatus(orderItemStatusDao.getStatusByCode(OrderItemStatusEnum.NEW.getCode()));
    new OrderItemDaoWrapper(aggregator, orderDaoFactory).create();
  }

  @Override
  public void update(OrderDataAggregator aggregator) throws Exception {
    new OrderItemDaoWrapper(aggregator, orderDaoFactory).update();
  }

  @Override
  public void update(OrderItem orderItem) {
    throw new UnsupportedOperationException();
  }

  private void updateOrderAfterOrderItemUpdate(Order order) {
    OrderUtils.setOrderReadiness(order);
    OrderUtils.setOrderCost(order);
    orderService.update(order);
  }

  @Override
  public void delete(OrderItem orderItem) {
    orderItemDao.delete(orderItem);

    // TODO ?
    Order order = orderItem.getOrder();
    order.setItemCount(order.getItemCount() - 1);
    orderService.update(order);


    updateServiceCount(orderItem, -1);
    Set<OrderItem> orderItems = orderItem.getOrder().getOrderItems();
    if (orderItems == null) {
      orderItems = new HashSet<OrderItem>();
      orderItem.getOrder().setOrderItems(orderItems);
    }
    orderItems.remove(orderItem);
    updateOrderAfterOrderItemUpdate(orderItem.getOrder());
  }

  private void updateServiceCount(OrderItem orderItem, int delta) {
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public OrderItemStatus getItemStatusById(int id) {
    OrderItemStatus status = orderItemStatusDao.getById(id);
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by id: " + id);
    }
    return status;
  }

  @Override
  public void setStatus(OrderItemStatusEnum status, OrderItem orderItem) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(status.getCode()));
    update(orderItem);
  }
}
