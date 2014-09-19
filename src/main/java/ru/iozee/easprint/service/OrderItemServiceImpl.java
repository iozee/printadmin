package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.OrderItemDao;
import ru.iozee.easprint.dao.OrderItemStatusDao;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.service.utils.OrderUtils;

import javax.transaction.Transactional;
import java.math.BigDecimal;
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
  private ServiceDao serviceDao;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  public OrderItemDao getOrderItemDao() {
    return orderItemDao;
  }

  public void setOrderItemDao(OrderItemDao orderItemDao) {
    this.orderItemDao = orderItemDao;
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
  public OrderItem create(OrderItem orderItem) {
    // set status
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.NEW));
    // set cost
    if (orderItem.getCost() == null || orderItem.getCost().equals(BigDecimal.ZERO)) {
      //orderItem.setCost(new BigDecimal(orderItem.getAmount()).multiply(new BigDecimal(orderItem.getService().getPrice())));
    }
    // creation
    OrderItem result = orderItemDao.create(orderItem);

    Set<OrderItem> orderItems = orderItem.getOrder().getOrderItems();
    if (orderItems == null) {
      orderItems = new HashSet<OrderItem>();
      orderItem.getOrder().setOrderItems(orderItems);
    }
    orderItems.add(orderItem);
    updateOrderAfterOrderItemUpdate(orderItem.getOrder());
    return result;
  }

  @Override
  public void update(OrderItem orderItem) {
   /* double dCost = orderItem.getService().getPrice() * orderItem.getAmount();
    BigDecimal cost = new BigDecimal(String.valueOf(dCost));
    orderItem.setCost(cost);
    orderItemDao.update(orderItem);
    updateOrderAfterOrderItemUpdate(orderItem.getOrder());*/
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
    /*ru.iozee.easprint.model.Service service = orderItem.getService();
    service.setOrderCount(service.getOrderCount() + delta);
    serviceDao.update(service);*/
  }

  public OrderItemStatus getStatusByCode(String code) {
    return orderItemStatusDao.getStatusByCode(code);
  }

  @Override
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  public OrderItemStatus getStatusByName(String name) {
    OrderItemStatus status = orderItemStatusDao.getByName(name);
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by name: " + name);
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

  public OrderItemStatusDao getOrderItemStatusDao() {
    return orderItemStatusDao;
  }

  public void setOrderItemStatusDao(OrderItemStatusDao orderItemStatusDao) {
    this.orderItemStatusDao = orderItemStatusDao;
  }

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }
}
