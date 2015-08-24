package ru.iozee.common.criteria;

import com.google.common.base.Strings;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.model.QOrder;
import ru.iozee.easprint.querydsl.model.QOrderItem;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public class QOrderHibernateCriteria extends QCommonHibernateCriteria<Order, QOrder> implements IOrderCriteria {

  public QOrderHibernateCriteria() {
  }

  public QOrderHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
    processOrderIdCondition(conditions);
    processClientCondition(conditions);
    processStatusCondition(conditions);
  }

  private void processOrderIdCondition(Map<String, Object> conditions) {
    String orderIdFilter = (String) conditions.get("orderId");
    if (!Strings.isNullOrEmpty(orderIdFilter)) {
      addOrderIdCondition(orderIdFilter);
    }
  }

  private void processClientCondition(Map<String, Object> conditions) {
    Client clientFilter = (Client) conditions.get("client");
    if (clientFilter != null) {
      addClientCondition(clientFilter);
    }
  }

  private void processStatusCondition(Map<String, Object> conditions) {
    OrderStatusEnum statusFilter = (OrderStatusEnum) conditions.get("status");
    if (statusFilter != null) {
      switch (statusFilter) {
        case NEW:
          addNewStatusCondition();
          break;
        case IN_WORK:
          addInWorkStatusCondition();
          break;
        case COMPLETE:
          addCompleteStatusCondition();
          break;
      }
    }
  }

  @Override
  public QOrder getEntity() {
    return QOrder.order;
  }

  @Override
  public IOrderCriteria addOrderIdCondition(String orderId) {
    setQuery(getQuery().where(getEntity().orderId.contains(orderId)));
    return this;
  }

  @Override
  public IOrderCriteria addClientCondition(Client client) {
    setQuery(getQuery().where(getEntity().client.eq(client)));
    return this;
  }

  @Override
  public IOrderCriteria addServicesCondition(Collection<Service> services) {
    setQuery(getQuery().innerJoin(getEntity().orderItems, QOrderItem.orderItem)
        .where(QOrderItem.orderItem.service.in(services)));
    return this;
  }

  @Override
  public IOrderCriteria addDateBetweenCondition(Date startDate, Date endDate) {
    setQuery(getQuery().where(getEntity().dateCreated.between(startDate, endDate)));
    return this;
  }

  @Override
  public IOrderCriteria addStartDateCondition(Date startDate) {
    setQuery(getQuery().where(getEntity().dateCreated.goe(startDate)));
    return this;
  }

  @Override
  public IOrderCriteria addEndDateCondition(Date endDate) {
    setQuery(getQuery().where(getEntity().dateCreated.loe(endDate)));
    return this;
  }

  @Override
  public IOrderCriteria addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {
    setQuery(getQuery().where(getEntity().cost.between(costFrom, costTo)));
    return this;
  }

  @Override
  public IOrderCriteria addCostFromCondition(BigDecimal costFrom) {
    setQuery(getQuery().where(getEntity().cost.goe(costFrom)));
    return this;
  }

  @Override
  public IOrderCriteria addCostToCondition(BigDecimal costTo) {
    setQuery(getQuery().where(getEntity().cost.loe(costTo)));
    return this;
  }

  @Override
  public IOrderCriteria addNewStatusCondition() {
    setQuery(getQuery().where(getEntity().readiness.eq((byte) 0)));
    return this;
  }

  @Override
  public IOrderCriteria addInWorkStatusCondition() {
    setQuery(getQuery().where(getEntity().readiness.between((byte) 1, (byte) 99)));
    return this;
  }

  @Override
  public IOrderCriteria addCompleteStatusCondition() {
    setQuery(getQuery().where(getEntity().readiness.eq((byte) 100)));
    return this;
  }

}
