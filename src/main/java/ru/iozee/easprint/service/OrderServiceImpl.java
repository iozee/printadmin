package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@org.springframework.stereotype.Service
@Transactional(propagation = Propagation.MANDATORY)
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
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Order> getAll() {
    return orderDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Order> getAllByCriteria(DataGridSortWrapper wrapper) {
    return orderDao.getAllByCriteria(wrapper);
  }

  @Override
  public Order create(Order order) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Order create(Order order, Map<OrderItem, OrderDataAggregator> aggregatorMap) throws Exception {
    order.setOrderId(getNewOrderId());

    BigDecimal totalOrderCost = BigDecimal.ZERO;
    for (OrderDataAggregator aggregator : aggregatorMap.values()) {
      aggregator.updateOrderItemCost();
      totalOrderCost = totalOrderCost.add(aggregator.getCost());
    }
    order.setCost(totalOrderCost);

    order.setDateCreated(new Date());

    OrderStatus orderStatus = orderStatusDao.getStatusByCode(EAPrintConsts.OrderStatusCode.NEW);
    order.setStatus(orderStatus);

    order.setItemCount(order.getOrderItems().size());

    // creating order items
    Order newOrder = orderDao.create(order);
    for (OrderItem orderItem : order.getOrderItems()) {
      OrderDataAggregator orderDataAggregator = aggregatorMap.get(orderItem);
      if (orderDataAggregator == null) {
        throw new Exception("OrderDataAggregator asoosiated with orderItem is null");
      }
      orderItemService.create(orderItem, orderDataAggregator);
    }
    return newOrder;
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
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
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Order> getOrdersByClient(Client client) {
    return orderDao.getOrdersByClient(client);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public OrderStatus getStatusByName(String name) {
    return orderStatusDao.getByName(name);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public OrderStatus getStatusByCode(String code) {
    return orderStatusDao.getStatusByCode(code);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<OrderStatus> getAllStatuses() {
    return orderStatusDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public Order getFirstOrder() {
    return orderDao.getFirstDESC("id");
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public Order getOrderById(int orderId) {
    return orderDao.getById(orderId);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public int getOrdersCountByCode(String code) {
    return orderDao.getOrdersCountByStatus(orderStatusDao.getStatusByCode(code));
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public synchronized String getNewOrderId() {
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyMM");
    return dateFormat.format(new Date()) + (getFirstOrder().getId() + 1);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public Material getMaterialByName(String name) {
    return materialDao.getByName(name);
  }
}
