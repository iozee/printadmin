package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.OrderItemStatus;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Repository
public class OrderItemStatusDao extends HibernateDaoImpl<OrderItemStatus> {

  public OrderItemStatus getStatusByCode(OrderItemStatusEnum status) {
    OrderItemStatus result = CriteriaUtils.getAndCast(createCriteria().add(Restrictions.eq("code", status.toString())));
    if (result == null) {
      throw new IllegalArgumentException("Error getting order item status by status: " + status.toString());
    }
    return result;
  }

}
