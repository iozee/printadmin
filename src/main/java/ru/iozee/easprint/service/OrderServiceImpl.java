package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.dao.LaminationHibernateDao;
import ru.iozee.easprint.dao.MaterialDao;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.dao.OrderStatusDao;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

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
  private LaminationHibernateDao laminationDao;

  @Autowired
  private ClientService clientService;

  @Override
  public Order create(Order order, List<OrderItem> orderItemList) {
    order.setDateCreated(new Date());
    order.setTimeCreated(new Date());
    order.setOrderId(getNewOrderId());
    order = orderDao.create(order);
    order.setOrderItems(new HashSet<OrderItem>(orderItemList));
    for (OrderItem orderItem : orderItemList) {
      orderItemService.createOrderItem(orderItem);
    }
    return order;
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
    orderDao.delete(order);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Order> getOrdersByClient(Client client) {
    OrderCriteria criteria = new OrderCriteria();
    criteria.setClient(client);
    return orderDao.getAllByCriteria(criteria);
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
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional(readOnly = true)
  public int getOrdersCountByStatus(OrderStatusEnum status) {
    OrderCriteria criteria = new OrderCriteria();
    criteria.setStatus(status);
    return orderDao.getCountByCriteria(criteria);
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
  @Transactional(readOnly = true)
  public Order getById(int id) {
    return orderDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Order> getAllByCriteria(OrderCriteria criteria) {
    return orderDao.getAllByCriteria(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public int getCountByCriteria(OrderCriteria criteria) {
    return orderDao.getCountByCriteria(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Order> getAll() {
    return orderDao.getAll();
  }

}
