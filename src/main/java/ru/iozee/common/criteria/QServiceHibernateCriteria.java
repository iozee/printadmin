package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.model.QService;

public class QServiceHibernateCriteria extends QCommonHibernateCriteria<Service, QService> implements IServiceCriteria {

  @Override
  public IServiceCriteria addOrderByOrderItemsCountCondition() {
    setQuery(getQuery().orderBy(QService.service.orderItemsCount.desc()));
    return this;
  }

  @Override
  public QService getEntity() {
    return QService.service;
  }
}
