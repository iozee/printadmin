package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderItemDao;
import ru.iozee.easprint.dao.OrderItemStatusDao;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;

import javax.transaction.Transactional;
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
  private OrderDao orderDao;

  @Autowired
  private ServiceDao serviceDao;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  public OrderItemDao getOrderItemDao() {
    return orderItemDao;
  }

  public void setOrderItemDao(OrderItemDao orderItemDao) {
    this.orderItemDao = orderItemDao;
  }

  public OrderDao getOrderDao() {
    return orderDao;
  }

  public void setOrderDao(OrderDao orderDao) {
    this.orderDao = orderDao;
  }

  public ServiceDao getServiceDao() {
    return serviceDao;
  }

  public void setServiceDao(ServiceDao serviceDao) {
    this.serviceDao = serviceDao;
  }

  @Override
  public List<OrderItem> getAll() {
    return orderItemDao.getAll();
  }

  @Override
  public void create(OrderItem orderItem) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.NEW));
    orderItemDao.create(orderItem);
    changeOrderItemsCount(orderItem, true);
    changeServiceCount(orderItem, true);
    Set<OrderItem> orderItems = orderItem.getOrder().getOrderItems();
    if (orderItems == null) {
      orderItems = new HashSet<OrderItem>();
      orderItem.getOrder().setOrderItems(orderItems);
    }
    orderItems.add(orderItem);
  }

  @Override
  public void update(OrderItem orderItem) {
    orderItemDao.update(orderItem);
  }

  @Override
  public void delete(OrderItem orderItem) {
    orderItemDao.delete(orderItem);
    changeOrderItemsCount(orderItem, false);
    changeServiceCount(orderItem, false);
    Set<OrderItem> orderItems = orderItem.getOrder().getOrderItems();
    if (orderItems == null) {
      orderItems = new HashSet<OrderItem>();
      orderItem.getOrder().setOrderItems(orderItems);
    }
    orderItems.remove(orderItem);
  }

  private void changeServiceCount(OrderItem orderItem, boolean isIncremented) {
    ru.iozee.easprint.model.Service service = orderItem.getService();
    int delta = isIncremented ? 1 : -1;
    service.setOrderCount(service.getOrderCount() + delta);
    serviceDao.update(service);
  }

  private void changeOrderItemsCount(OrderItem orderItem, boolean isIncremented) {
    Order order = orderItem.getOrder();
    int delta = isIncremented ? 1 : -1;
    order.setItemCount(order.getItemCount() + delta);
    orderDao.update(order);
  }

  public OrderItemStatus getStatusByCode(String code) {
    return orderItemStatusDao.getStatusByCode(code);
  }

  @Override
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  public OrderItemStatus getStatusByName(String s) {
    return orderItemStatusDao.getStatusByName(s);
  }

  @Override
  public void completeOrderItem(OrderItem orderItem) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.COMPLETE));
    orderItemDao.update(orderItem);
  }

  public OrderItemStatusDao getOrderItemStatusDao() {
    return orderItemStatusDao;
  }

  public void setOrderItemStatusDao(OrderItemStatusDao orderItemStatusDao) {
    this.orderItemStatusDao = orderItemStatusDao;
  }
}
