package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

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
  private ServiceDao serviceDao;

  @Autowired
  private OrderStatusDao orderStatusDao;

  @Autowired
  private MaterialDao materialDao;

  @Autowired
  private OrderItemService orderItemService;

  @Override
  public List<Order> getAll() {
    return orderDao.getAll();
  }

  @Override
  public List<Order> getAllByCriteria(DataGridSortWrapper wrapper) {
    return orderDao.getAllByCriteria(wrapper);
  }

  @Override
  public Order create(Order order) {
    order.setOrderId(getNewOrderId());
    if (order.getCost() == null) {
      order.setCost(BigDecimal.ZERO);
    }
    order.setDateCreated(new Date());
    OrderStatus orderStatus = orderStatusDao.getStatusByCode(EAPrintConsts.OrderStatusCode.NEW);
    order.setStatus(orderStatus);
    Order newOrder = orderDao.create(order);
   /*Client client = order.getClient();
    client.setOrdersCount(client.getOrdersCount() + 1);
    clientDao.update(client);
    order.setClient(client);   */
    return newOrder;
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
    return orderStatusDao.getByName(name);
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
  public synchronized String getNewOrderId() {
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyMM");
    return dateFormat.format(new Date()) + (getFirstOrder().getId() + 1);
  }

  @Override
  public void create(Order order, List<OrderItem> orderItems) {
    Order newOrder = create(order);
    Set<OrderItem> orderItemSet = new HashSet<OrderItem>(orderItems.size());
    BigDecimal totalOrderCost = BigDecimal.ZERO;
    // times the service is used throughout the order
    Set<Service> serviceTimes = new HashSet<Service>(orderItems.size());
    for (OrderItem orderItem : orderItems) {
      orderItem.setOrder(newOrder);
      orderItemSet.add(orderItemService.create(orderItem));
      totalOrderCost = totalOrderCost.add(orderItem.getCost());

      Service service = orderItem.getService();
      //service.setOrderCount(service.getOrderCount() + 1);
      serviceTimes.add(service);
    }
    order.setOrderItems(orderItemSet);
    order.setCost(totalOrderCost);
    order.setItemCount(orderItems.size());
    orderDao.update(order);

    for (Service service : serviceTimes) {
      serviceDao.update(service);
    }
  }

  @Override
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  public Material getMaterialByName(String name) {
    return materialDao.getByName(name);
  }
}
