package ru.iozee.common.criteria;

import com.google.common.base.Strings;
import org.springframework.context.annotation.Scope;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.QOrder;
import ru.iozee.easprint.querydsl.QOrderItem;
import ru.iozee.easprint.service.OrderSearchBean;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Scope(value = "prototype")
public class QOrderHibernateCriteria extends QCommonHibernateCriteria<Order, QOrder> implements IOrderCriteria {

  @Transactional(readOnly = true)
  @Override
  public List<Order> getAllByCriteria(OrderSearchBean searchBean) {
    addOrderIdCondition(searchBean.getOrderId());
    addStartDateCondition(searchBean.getStartDate());
    addEndDateCondition(searchBean.getEndDate());
    addDateBetweenCondition(searchBean.getStartDate(), searchBean.getEndDate());
    addCostFromCondition(searchBean.getCostFrom());
    addCostToCondition(searchBean.getCostTo());
    addCostBetweenCondition(searchBean.getCostFrom(), searchBean.getCostTo());
    addClientCondition(searchBean.getClient());
    addStatusCondition(searchBean.getStatus());
    addServicesCondition(searchBean.getServices());
    return getAll();
  }

  @Transactional(readOnly = true)
  @Override
  public int getCountByCriteria(OrderSearchBean searchBean) {
    return getCount();
  }

  @Override
  protected QOrder getEntity() {
    return QOrder.order;
  }

  /*
  public QOrderHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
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

  private void addClientCondition(Client client) {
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
