package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.MyCriteria;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.dao.LaminationDao;
import ru.iozee.easprint.dao.MaterialDao;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderStatusDao;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

import java.io.Serializable;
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
@Transactional
public class OrderServiceImpl implements OrderService, Serializable {

  @Autowired
  private OrderDao orderDao;

  @Autowired
  private OrderStatusDao orderStatusDao;

  @Autowired
  private MaterialDao materialDao;

  @Autowired
  private OrderItemService orderItemService;

  @Autowired
  private LaminationDao laminationDao;

  @Override
  @Transactional(readOnly = true)
  public Order getById(int id) {
    return orderDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Order> getAll() {
    return orderDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Order> getAllByCriteria(MyCriteria criteria) {
    return orderDao.getAll(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public int getObjectsCount(MyCriteria criteria) {
    return orderDao.getAllCount(criteria);
  }

  @Override
  public Order create(Order order) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void create(Order order, Map<OrderItem, OrderDataAggregator> aggregatorMap) throws Exception {
    order.setOrderId(getNewOrderId());

    BigDecimal totalOrderCost = BigDecimal.ZERO;
    for (OrderDataAggregator aggregator : aggregatorMap.values()) {
      aggregator.updateOrderItemCost();
      totalOrderCost = totalOrderCost.add(aggregator.getCost());
    }
    order.setCost(totalOrderCost);

    order.setDateCreated(new Date());

    OrderStatus orderStatus = orderStatusDao.getStatusByCode(OrderStatusEnum.NEW.toString());
    order.setStatus(orderStatus);

    order.setItemCount(order.getOrderItems().size());

    // creating order items
    orderDao.create(order);
    for (OrderItem orderItem : order.getOrderItems()) {
      OrderDataAggregator orderDataAggregator = aggregatorMap.get(orderItem);
      if (orderDataAggregator == null) {
        throw new Exception("OrderDataAggregator associated with orderItem is null");
      }
      orderItemService.create(orderItem, orderDataAggregator);
    }
  }

  @Override
  @Transactional(readOnly = true)
  public List<Lamination> getAllLaminations() {
    return laminationDao.getAll();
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
  @Transactional(readOnly = true)
  public List<Order> getOrdersByClient(Client client) {
    return orderDao.getOrdersByClient(client);
  }

  @Override
  @Transactional(readOnly = true)
  public OrderStatus getStatusById(int id) {
    return orderStatusDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public OrderStatus getStatusByCode(String code) {
    return orderStatusDao.getStatusByCode(code);
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrderStatus> getAllStatuses() {
    return orderStatusDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public Order getFirstOrder() {
    return orderDao.getFirstDESC("id");
  }

  @Override
  @Transactional(readOnly = true)
  public int getOrdersCountByStatus(OrderStatusEnum status) {
    return orderDao.getOrdersCountByStatus(orderStatusDao.getStatusByCode(status.toString()));
  }

  @Override
  @Transactional(readOnly = true)
  public synchronized String getNewOrderId() {
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyMM");
    Order firstOrder = getFirstOrder();
    return dateFormat.format(new Date()) + ((firstOrder == null ? 0 : firstOrder.getId()) + 1);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @SuppressWarnings("unchecked")
  @Override
  @Transactional(readOnly = true)
  public <Entity extends CommonEntity> Entity getEntityById(int id, Class<Entity> cls) {
    if (cls == Material.class) {
      return (Entity) materialDao.getById(id);
    }
    if (cls == Lamination.class) {
      return (Entity) laminationDao.getById(id);
    }
    throw new IllegalArgumentException();
  }

  @Override
  public int getAllCount() {
    return orderDao.getAllCount();
  }
}
