package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.dao.LaminationDao;
import ru.iozee.easprint.dao.MaterialDao;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderStatusDao;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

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

  @Autowired
  private ClientService clientService;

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
  public List<Order> getAllByCriteria(CommonCriteria criteria) {
    return orderDao.getByCriteria(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public int getObjectsCount(CommonCriteria criteria) {
    return orderDao.getCountByCriteria(criteria);
  }

  @Override
  public Order create(Order order) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Order create(Order order, List<OrderItem> orderItemList) {
    order.setOrderId(getNewOrderId());
    order.setDateCreated(new Date());
    OrderStatus orderStatus = orderStatusDao.getStatusByCode(OrderStatusEnum.NEW.toString());
    order.setStatus(orderStatus);
    order.setItemCount(orderItemList.size());
    order.setCost(getOrderCost(orderItemList));
    updateClientOrdersCount(order, 1);
    order = orderDao.create(order);
    order.setOrderItems(new HashSet<OrderItem>(orderItemList));
    for (OrderItem orderItem : orderItemList) {
      orderItemService.create(orderItem);
    }
    return order;
  }

  private void updateClientOrdersCount(Order order, int delta) {
    int ordersCount = order.getClient().getOrdersCount() + delta;
    if (ordersCount < 0) {
      ordersCount = 0;
    }
    order.getClient().setOrdersCount(ordersCount);
    clientService.update(order.getClient());
  }

  private BigDecimal getOrderCost(List<OrderItem> orderItemList) {
    BigDecimal result = BigDecimal.ZERO;
    for (OrderItem orderItem : orderItemList) {
      result = result.add(orderItem.getCost());
    }
    return result;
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
    for (OrderItem orderItem : order.getOrderItems()) {
      orderItemService.deleteWithoutOrderUpdate(orderItem);
    }
    updateClientOrdersCount(order, -1);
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
