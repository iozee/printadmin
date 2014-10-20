package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.service.utils.OrderUtils;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.builders.CommonCreator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService {

  @Autowired
  private OrderItemDao orderItemDao;

  @Autowired
  private OrderService orderService;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  @Autowired
  private DaoHolder daoHolder;

  @Override
  public OrderItem getById(int id) {
    return orderItemDao.getById(id);
  }

  @Override
  public List<OrderItem> getAll() {
    return orderItemDao.getAll();
  }

  @Override
  public OrderItem create(OrderItem entity) {
    throw new UnsupportedOperationException();
  }

  @Override
  public OrderItem create(OrderItem orderItem, OrderDataAggregator aggregator) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.NEW));
    orderItem.setCost(aggregator.getCost());
    orderItem.setAmount(aggregator.getAmount());
    orderItemDao.create(orderItem);
    new CommonCreator(aggregator, daoHolder).create();
    return orderItem;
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
  public OrderItemStatus getStatusByCode(String code) {
    return orderItemStatusDao.getStatusByCode(code);
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public OrderItemStatus getStatusById(int id) {
    OrderItemStatus status = orderItemStatusDao.getById(id);
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by id: " + id);
    }
    return status;
  }

  @Override
  public void setStatus(String status, OrderItem orderItem) {
    if (Strings.isNullOrEmpty(status)) {
      throw new IllegalArgumentException("Error updating order item status: value provided is incorrect (" + status + ")");
    }
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(status));
    update(orderItem);
  }
}
