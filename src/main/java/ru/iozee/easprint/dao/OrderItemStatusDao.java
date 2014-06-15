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
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("name", name)));
  }

  public OrderItemStatus getStatusByCode(String code) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("code", code)));
  }
}
