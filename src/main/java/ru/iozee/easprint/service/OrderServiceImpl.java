package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderStatusDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;

import javax.transaction.Transactional;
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
  private OrderDao dao;

  @Autowired
  private ClientDao clientDao;

  @Autowired
  private OrderStatusDao orderStatusDao;

  public OrderDao getDao() {
    return dao;
  }

  public void setDao(OrderDao dao) {
    this.dao = dao;
  }

  @Override
  public List<Order> getAll() {
    return dao.getAll();
  }

  @Override
  public List<Order> getAllByCriteria(DataGridSortWrapper wrapper) {
    return dao.getAllByCriteria(wrapper);
  }

  @Override
  public void create(Order order) {
    order.setDateCreated(new Date());
    OrderStatus orderStatus = orderStatusDao.getStatusByCode(EAPrintConsts.OrderStatusCode.NEW);
    order.setStatus(orderStatus);
    dao.create(order);
    Client client = order.getClient();
    client.setOrdersCount(client.getOrdersCount() + 1);
    clientDao.update(client);
  }

  @Override
  public int getAllCount() {
    return dao.getAllRowCount();
  }

  @Override
  public void update(Order order) {
    dao.update(order);
  }

  @Override
  public void delete(Order order) {
    dao.delete(order);
  }

  @Override
  public List<Order> getOrdersByClient(Client client) {
    return dao.getOrdersByClient(client);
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
}
