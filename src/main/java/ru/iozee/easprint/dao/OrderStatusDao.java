package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.OrderStatus;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Repository
public class OrderStatusDao extends CommonDaoImpl<OrderStatus> {
  public OrderStatus getStatusByName(String name) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("name", name)));
  }

  public OrderStatus getStatusByCode(String code) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("code", code)));
  }
}
