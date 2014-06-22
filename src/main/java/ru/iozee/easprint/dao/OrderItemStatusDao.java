package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.OrderItemStatus;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Repository
public class OrderItemStatusDao extends CommonDaoImpl<OrderItemStatus> {
  public OrderItemStatus getStatusByName(String name) {
    OrderItemStatus status = CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("name", name)));
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by name: " + name);
    }
    return status;
  }

  public OrderItemStatus getStatusByCode(String code) {
    OrderItemStatus status = CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("code", code)));
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by code: " + code);
    }
    return status;
  }
}
