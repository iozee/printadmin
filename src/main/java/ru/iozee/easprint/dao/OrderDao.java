package ru.iozee.easprint.dao;

import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;

import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class OrderDao extends CommonDaoImpl<Order> {

  public List<Order> getOrdersByClient(Client client) {
    return CriteriaUtils.listAndCast(createCriteria().add(Restrictions.eq("client", client)));
  }

  public int getOrdersCountByStatus(OrderStatus status) {
    return ((Number) createCriteria().add(Restrictions.eq("status", status)).setProjection(Projections.rowCount()).uniqueResult()).intValue();
  }

  public final int getAllCount() {
    return ((Number) createCriteria().setProjection(Projections.rowCount()).uniqueResult()).intValue();
  }

}
