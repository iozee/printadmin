package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.repositories.OrderDao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.io.Serializable;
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

  @PersistenceContext
  private EntityManager entityManager;

  @Override
  public List<Order> getOrdersByClient(Client client) {
    return null;
  }

  @Override
  public OrderStatus getStatusById(int id) {
    return null;
  }

  @Override
  public OrderStatus getStatusByCode(String code) {
    return null;
  }

  @Override
  public List<OrderStatus> getAllStatuses() {
    return null;
  }

  @Override
  public int getOrdersCountByStatus(OrderStatusEnum status) {
    return 0;
  }

  @Override
  public String getNewOrderId() {
    return null;
  }

  @Override
  public List<Material> getAllMaterials() {
    return null;
  }

  @Override
  public <Entity extends CommonEntity> Entity getEntityById(int id, Class<Entity> cls) {
    return null;
  }

  @Override
  public int getAllCount() {
    return 0;
  }

  @Override
  public List<Lamination> getAllLaminations() {
    return null;
  }

  @Override
  public Order create(Order order, List<OrderItem> orderItemList) {
    return null;
  }

  @Override
  public void update(Order entity) {

  }

  @Override
  public void delete(Order entity) {

  }

  @Override
  public void refreshOrderInSession(Order order) {

  }

  @Override
  public Order getById(int id) {
    return null;
  }

  @Override
  public List<Order> getAllByCriteria(CommonCriteria criteria) {
    return (List<Order>) orderDao.findAll();
    /*
    QOrder order = QOrder.order;
    JPAQuery query = new JPAQuery(entityManager);
    query.from(order).list(order);
     */
  }

  @Override
  public int getObjectsCount(CommonCriteria criteria) {
    return 0;
  }
}
