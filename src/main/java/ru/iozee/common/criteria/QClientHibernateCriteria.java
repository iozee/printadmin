package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.querydsl.QClient;

public class QClientHibernateCriteria extends QCommonHibernateCriteria<Client, QClient> implements IClientCriteria {

  public QClientHibernateCriteria() {
  }

  /*
  public QClientHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit);
  }
  */

  @Override
  protected QClient getEntity() {
    return QClient.client;
  }

  @Override
  public void addNameCondition(String name) {
    getQuery().where(getEntity().name.containsIgnoreCase(name));
  }

  @Override
  public void addMobileFirstCondition(String mobileFirst) {
    getQuery().where(getEntity().mobileFirst.equalsIgnoreCase(mobileFirst));
  }

  @Override
  public void addPhoneFirstCondition(String phoneFirst) {
    getQuery().where(getEntity().phoneFirst.equalsIgnoreCase(phoneFirst));
  }

  @Override
  public void addEmailCondition(String email) {
    getQuery().where(getEntity().email.containsIgnoreCase(email));
  }

  @Override
  public void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo) {
    getQuery().where(getEntity().ordersCount.between(ordersCountFrom, ordersCountTo));
  }

  @Override
  public void addOrdersCountFromCondition(Integer ordersCountFrom) {
    getQuery().where(getEntity().ordersCount.goe(ordersCountFrom));
  }

  @Override
  public void addOrdersCountToCondition(Integer ordersCountTo) {
    getQuery().where(getEntity().ordersCount.loe(ordersCountTo));
  }
}
