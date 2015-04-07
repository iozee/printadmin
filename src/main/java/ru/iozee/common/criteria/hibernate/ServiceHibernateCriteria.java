package ru.iozee.common.criteria.hibernate;

import ru.iozee.common.dao.MySortOrder;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public final class ServiceHibernateCriteria extends CommonHibernateCriteria {

  public ServiceHibernateCriteria() {
    super();
  }

  public ServiceHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  public ServiceHibernateCriteria addOrderByOrderItemsCountCondition() {
    addOrderByCondition("orderItemsCount", MySortOrder.DESCENDING);
    return this;
  }

}
