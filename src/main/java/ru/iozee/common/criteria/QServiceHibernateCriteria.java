package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.QService;

public class QServiceHibernateCriteria extends QCommonHibernateCriteria<Service, QService> implements IServiceCriteria {

  @Override
  public IServiceCriteria addOrderByOrderItemsCountCondition() {
    getQuery().orderBy(QService.service.orderItemsCount.desc());
    return this;
  }

  @Override
  protected QService getEntity() {
    return QService.service;
  }
}
