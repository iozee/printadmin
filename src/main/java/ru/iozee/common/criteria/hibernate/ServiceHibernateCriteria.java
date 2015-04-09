package ru.iozee.common.criteria.hibernate;

import ru.iozee.common.criteria.IServiceCriteria;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.ServiceService;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public final class ServiceHibernateCriteria extends CommonHibernateCriteria<Service> implements IServiceCriteria {

  public ServiceHibernateCriteria(ServiceService service) {
    super(service);
  }

  public ServiceHibernateCriteria(ServiceService service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(service, firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  @Override
  public IServiceCriteria addOrderByOrderItemsCountCondition() {
    addOrderByCondition("orderItemsCount", MySortOrder.DESCENDING);
    return this;
  }

}
