package ru.iozee.common.criteria;

import com.google.common.base.Strings;
import com.mysema.query.jpa.JPQLQuery;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.QClient;
import ru.iozee.easprint.service.ClientCriteria;

public class QClientRepository extends QCommonHibernateRepository<Client, QClient, ClientCriteria> {

  @Override
  protected QClient getEntity() {
    return QClient.client;
  }

  private void addNameCondition(String name) {
    if (!Strings.isNullOrEmpty(name)) {
      getQuery().where(getEntity().name.containsIgnoreCase(name));
    }
  }

  private void addMobileFirstCondition(String mobileFirst) {
    if (!Strings.isNullOrEmpty(mobileFirst)) {
      getQuery().where(getEntity().mobileFirst.equalsIgnoreCase(mobileFirst));
    }
  }

  private void addPhoneFirstCondition(String phoneFirst) {
    if (!Strings.isNullOrEmpty(phoneFirst)) {
      getQuery().where(getEntity().phoneFirst.equalsIgnoreCase(phoneFirst));
    }
  }

  private void addEmailCondition(String email) {
    if (!Strings.isNullOrEmpty(email)) {
      getQuery().where(getEntity().email.containsIgnoreCase(email));
    }
  }

  private void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo) {
    if (ordersCountFrom != null && ordersCountTo != null) {
      getQuery().where(getEntity().ordersCount.between(ordersCountFrom, ordersCountTo));
    }
  }

  private void addOrdersCountFromCondition(Integer ordersCountFrom) {
    if (ordersCountFrom != null) {
      getQuery().where(getEntity().ordersCount.goe(ordersCountFrom));
    }
  }

  private void addOrdersCountToCondition(Integer ordersCountTo) {
    if (ordersCountTo != null) {
      getQuery().where(getEntity().ordersCount.loe(ordersCountTo));
    }
  }

  @Override
  protected JPQLQuery applyCriteria(ClientCriteria criteria) {
    addNameCondition(criteria.getName());
    addMobileFirstCondition(criteria.getMobileFirst());
    addPhoneFirstCondition(criteria.getPhoneFirst());
    addEmailCondition(criteria.getEmail());
    addOrdersCountFromCondition(criteria.getOrdersCountFrom());
    addOrdersCountToCondition(criteria.getOrdersCountTo());
    addOrdersCountBetweenCondition(criteria.getOrdersCountFrom(), criteria.getOrdersCountTo());
    return getQuery();
  }

}
