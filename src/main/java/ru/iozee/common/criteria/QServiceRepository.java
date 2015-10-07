package ru.iozee.common.criteria;

import ru.iozee.easprint.model.QService;
import ru.iozee.easprint.model.Service;

public class QServiceRepository extends QCommonHibernateRepository<Service, QService>  {

  private void addOrderByOrderItemsCountCondition() {
    getQuery().orderBy(QService.service.orderItemsCount.desc());
  }

  @Override
  protected QService getEntity() {
    return QService.service;
  }

}
