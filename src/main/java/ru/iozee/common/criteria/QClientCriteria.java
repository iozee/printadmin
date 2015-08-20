package ru.iozee.common.criteria;

import ru.iozee.common.dao.MySortOrder;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.querydsl.model.QClient;
import ru.iozee.easprint.service.ClientService;

import java.util.Map;

public class QClientCriteria extends QCommonCriteria<Client, QClient> implements IClientCriteria {

  public QClientCriteria() {
  }

  public QClientCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  @Override
  public QClient getEntity() {
    return QClient.client;
  }

  @Override
  public void addNameCondition(String name) {
    setQuery(getQuery().where(getEntity().name.containsIgnoreCase(name)));
  }

  @Override
  public void addMobileFirstCondition(String mobileFirst) {
    setQuery(getQuery().where(getEntity().mobileFirst.equalsIgnoreCase(mobileFirst)));
  }

  @Override
  public void addPhoneFirstCondition(String phoneFirst) {
    setQuery(getQuery().where(getEntity().phoneFirst.equalsIgnoreCase(phoneFirst)));
  }

  @Override
  public void addEmailCondition(String email) {
    setQuery(getQuery().where(getEntity().email.containsIgnoreCase(email)));
  }

  @Override
  public void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo) {
    setQuery(getQuery().where(getEntity().ordersCount.between(ordersCountFrom, ordersCountTo)));
  }

  @Override
  public void addOrdersCountFromCondition(Integer ordersCountFrom) {
    setQuery(getQuery().where(getEntity().ordersCount.goe(ordersCountFrom)));
  }

  @Override
  public void addOrdersCountToCondition(Integer ordersCountTo) {
    setQuery(getQuery().where(getEntity().ordersCount.loe(ordersCountTo)));
  }
}
