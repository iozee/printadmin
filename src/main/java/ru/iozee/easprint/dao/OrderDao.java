package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.model.Order;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class OrderDao extends CommonDaoImpl<Order> {
  @Override
  protected Class<Order> getEntityClass() {
    return Order.class;
  }
}
