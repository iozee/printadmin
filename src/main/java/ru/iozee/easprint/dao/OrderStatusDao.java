package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.OrderStatus;

@Repository
public class OrderStatusDao extends HibernateDaoImpl<OrderStatus> {

  public OrderStatus getStatusByCode(String code) {
    return CriteriaUtils.getAndCast(createCriteria().add(Restrictions.eq("code", code)));
  }

}
