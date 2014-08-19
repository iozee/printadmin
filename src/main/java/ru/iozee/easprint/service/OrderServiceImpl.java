package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderStatusDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderStatus;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@org.springframework.stereotype.Service
@Transactional
public class OrderServiceImpl implements OrderService {

  @Autowired
  private OrderDao orderDao;

  @Autowired
  private ClientDao clientDao;

  @Autowired
  private OrderStatusDao orderStatusDao;

  public OrderDao getOrderDao() {
    return orderDao;
  }

  public void setOrderDao(OrderDao orderDao) {
    this.orderDao = orderDao;
  }

  @Override
  public List<Order> getAll() {
    return orderDao.getAll();
  }

  @Override
  public List<Order> getAllByCriteria(DataGridSortWrapper wrapper) {
    return orderDao.getAllByCriteria(wrapper);
  }

  @Override
  public void create(Order order) {
    order.setOrderId(getNewOrderId());
    if (order.getCost() == null) {
      order.setCost(BigDecimal.ZERO);
    }
    order.setDateCreated(new Date());
    OrderStatus orderStatus = orderStatusDao.getStatusByCode(EAPrintConsts.OrderStatusCode.NEW);
    order.setStatus(orderStatus);
    orderDao.create(order);
    Client client = order.getClient();
    client.setOrdersCount(client.getOrdersCount() + 1);
    clientDao.update(client);
  }

  @Override
  public int getAllCount() {
    return orderDao.getAllRowCount();
  }

  @Override
  public void update(Order order) {
    orderDao.update(order);
  }

  @Override
  public void delete(Order order) {
    orderDao.delete(order);
  }

  @Override
  public List<Order> getOrdersByClient(Client client) {
    return orderDao.getOrdersByClient(client);
  }

  @Override
  public OrderStatus getStatusByName(String name) {
    return orderStatusDao.getStatusByName(name);
  }

  @Override
  public OrderStatus getStatusByCode(String code) {
    return orderStatusDao.getStatusByCode(code);
  }

  @Override
  public List<OrderStatus> getAllStatuses() {
    return orderStatusDao.getAll();
  }

  @Override
  public Order setOrderReadiness(Order order) {
    int readyOrderItems = 0;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (EAPrintConsts.OrderItemStatusCode.COMPLETE.equals(orderItem.getStatus().getCode())) {
        readyOrderItems++;
      }
    }
    order.setReadiness((int) ((double) readyOrderItems / order.getOrderItems().size() * 100));
    return order;
  }

  public ClientDao getClientDao() {
    return clientDao;
  }

  public void setClientDao(ClientDao clientDao) {
    this.clientDao = clientDao;
  }

  public OrderStatusDao getOrderStatusDao() {
    return orderStatusDao;
  }

  public void setOrderStatusDao(OrderStatusDao orderStatusDao) {
    this.orderStatusDao = orderStatusDao;
  }

  @Override
  public void changeOrderItemsCount(Order order, boolean isIncremented) {
    int delta = isIncremented ? 1 : -1;
    order.setItemCount(order.getItemCount() + delta);
    orderDao.update(order);
  }

  @Override
  public void setOrderCost(Order order) {
    BigDecimal totalCost = BigDecimal.ZERO;
    for (OrderItem orderItem : order.getOrderItems()) {
      totalCost = totalCost.add(orderItem.getCost());
    }
    order.setCost(totalCost);
  }

  @Override
  public Order getFirstOrder() {
    return orderDao.getFirstDESC("id");
  }

  @Override
  public Order getOrderById(int orderId) {
    return orderDao.getById(orderId);
  }

  @Override
  public int getOrdersCountByCode(String code) {
    return orderDao.getOrdersCountByStatus(orderStatusDao.getStatusByCode(code));
  }

  @Override
  public String getNewOrderId() {
    return String.valueOf(orderDao.getFirstDESC("id").getId() + 1);
  }
}
