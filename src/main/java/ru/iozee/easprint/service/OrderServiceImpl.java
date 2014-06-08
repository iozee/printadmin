package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.model.Order;

import javax.transaction.Transactional;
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
    dao.create(order);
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
}
