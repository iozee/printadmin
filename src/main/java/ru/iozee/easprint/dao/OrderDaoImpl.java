package ru.iozee.easprint.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import ru.iozee.common.criteria.QOrderRepository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderCriteria;

import java.util.List;

@Repository
public class OrderDaoImpl extends HibernateDaoImpl<Order> implements OrderDao {

  @Autowired
  @Lazy
  private QOrderRepository orderRepository;

  public List<Order> getOrdersByClient(Client client) {
    OrderCriteria criteria = new OrderCriteria();
    criteria.setClient(client);
    return orderRepository.getAllByCriteria(criteria);
  }

  public int getOrdersCountByStatus(OrderStatusEnum status) {
    OrderCriteria criteria = new OrderCriteria();
    criteria.setStatus(status);
    return orderRepository.getCountByCriteria(criteria);
  }

  @Override
  public List<Order> getAllByCriteria(OrderCriteria criteria) {
    return orderRepository.getAllByCriteria(criteria);
  }

  @Override
  public int getCountByCriteria(OrderCriteria criteria) {
    return orderRepository.getCountByCriteria(criteria);
  }

}
