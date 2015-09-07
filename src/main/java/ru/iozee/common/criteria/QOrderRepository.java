package ru.iozee.common.criteria;

import com.google.common.base.Strings;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.QOrder;
import ru.iozee.easprint.querydsl.QOrderItem;
import ru.iozee.easprint.service.OrderCriteria;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public class QOrderRepository extends QCriteriaHibernateRepository<Order, QOrder, OrderCriteria> {

  @PostConstruct
  public void init3() {
    System.out.println(3);
  }

  protected void applyCriteria(OrderCriteria criteria) {
    addOrderIdCondition(criteria.getOrderId());
    addStartDateCondition(criteria.getStartDate());
    addEndDateCondition(criteria.getEndDate());
    addDateBetweenCondition(criteria.getStartDate(), criteria.getEndDate());
    addCostFromCondition(criteria.getCostFrom());
    addCostToCondition(criteria.getCostTo());
    addCostBetweenCondition(criteria.getCostFrom(), criteria.getCostTo());
    addClientCondition(criteria.getClient());
    addStatusCondition(criteria.getStatus());
    addServicesCondition(criteria.getServices());
  }

  @Override
  protected QOrder getEntity() {
    return QOrder.order;
  }

  /*
  public QOrderRepository(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit);
    processOrderIdCondition(conditions);
    processClientCondition(conditions);
    processStatusCondition(conditions);
  }
  */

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

  private void addStatusCondition(OrderStatusEnum status) {
    if (status == null) {
      return;
    }
    switch (status) {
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

  private void addOrderIdCondition(String orderId) {
    if (!Strings.isNullOrEmpty(orderId)) {
      getQuery().where(getEntity().orderId.contains(orderId));
    }
  }

  public void addClientCondition(Client client) {
    if (client != null) {
      getQuery().where(getEntity().client.eq(client));
    }
  }

  private void addServicesCondition(Collection<Service> services) {
    if (services != null && !services.isEmpty()) {
      getQuery().innerJoin(getEntity().orderItems, QOrderItem.orderItem)
          .where(QOrderItem.orderItem.service.in(services));
    }
  }

  private void addDateBetweenCondition(Date startDate, Date endDate) {
    if (startDate != null && endDate != null) {
      getQuery().where(getEntity().dateCreated.between(startDate, endDate));
    }
  }

  private void addStartDateCondition(Date startDate) {
    if (startDate != null) {
      getQuery().where(getEntity().dateCreated.goe(startDate));
    }
  }

  private void addEndDateCondition(Date endDate) {
    if (endDate != null) {
      getQuery().where(getEntity().dateCreated.loe(endDate));
    }
  }

  private void addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {
    if (costFrom != null && costTo != null) {
      getQuery().where(getEntity().cost.between(costFrom, costTo));
    }
  }

  private void addCostFromCondition(BigDecimal costFrom) {
    if (costFrom != null) {
      getQuery().where(getEntity().cost.goe(costFrom));
    }
  }

  private void addCostToCondition(BigDecimal costTo) {
    if (costTo != null) {
      getQuery().where(getEntity().cost.loe(costTo));
    }
  }

  private void addNewStatusCondition() {
    getQuery().where(getEntity().readiness.eq((byte) 0));
  }

  private void addInWorkStatusCondition() {
    getQuery().where(getEntity().readiness.between((byte) 1, (byte) 99));
  }

  private void addCompleteStatusCondition() {
    getQuery().where(getEntity().readiness.eq((byte) 100));
  }

}
