package ru.iozee.common.criteria;

import ru.iozee.common.dao.MySortOrder;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public final class ServiceCriteria extends CommonCriteria {

  public ServiceCriteria() {
    super();
  }

  public ServiceCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  public ServiceCriteria addOrderByOrderItemsCountCondition() {
    addOrderByCondition("orderItemsCount", MySortOrder.DESCENDING);
    return this;
  }

}
