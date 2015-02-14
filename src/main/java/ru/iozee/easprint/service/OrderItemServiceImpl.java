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
import ru.iozee.easprint.service.orders.utils.OrderUtils;

import java.io.Serializable;
import java.util.List;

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
  public OrderItem create(OrderItem orderItem) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(OrderItemStatusEnum.NEW));
    return orderItemDao.create(orderItem);
  }

  @Override
  public void deleteWithoutOrderUpdate(OrderItem orderItem) {
    orderItemDao.delete(orderItem);
  }

  @Override
  public void update(OrderItem orderItem) {
    orderItemDao.update(orderItem);
  }

  @Override
  public void delete(OrderItem orderItem) {
    orderItemDao.delete(orderItem);
    Order order = orderItem.getOrder();
    order.getOrderItems().remove(orderItem);
    order.setItemCount(order.getItemCount() - 1);
    OrderUtils.setOrderReadiness(order);
    OrderUtils.setOrderCost(order);
    orderService.update(order);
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
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(status));
    update(orderItem);
  }

  @Override
  public Order addOrderItem(OrderItem orderItem) {
    Order order = orderItem.getOrder();
    order.getOrderItems().add(create(orderItem));
    order.setItemCount(order.getOrderItems().size());
    orderService.update(order);
    return order;
  }
}
