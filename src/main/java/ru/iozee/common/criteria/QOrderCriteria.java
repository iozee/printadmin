package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.querydsl.model.QOrder;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

public class QOrderCriteria extends QCommonCriteria<Order, QOrder> implements IOrderCriteria {

  public QOrderCriteria() {
    super(QOrder.order);
  }

  @Override
  public void addOrderIdCondition(String orderId) {
    addCondition(getEntity().orderId.contains(orderId));
  }

  @Override
  public void addClientCondition(Client client) {
    addCondition(getEntity().client.eq(client));
  }

  @Override
  public void addServicesCondition(Collection<Service> services) {

  }

  @Override
  public void addDateBetweenCondition(Date startDate, Date endDate) {

  }

  @Override
  public void addStartDateCondition(Date startDate) {

  }

  @Override
  public void addEndDateCondition(Date endDate) {

  }

  @Override
  public void addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {

  }

  @Override
  public void addCostFromCondition(BigDecimal costFrom) {

  }

  @Override
  public void addCostToCondition(BigDecimal costTo) {

  }

  @Override
  public void addStatusCondition(OrderStatus status) {

  }

  @Override
  public void addNewStatusCondition() {

  }

  @Override
  public void addInWorkStatusCondition() {

  }

  @Override
  public void addCompleteStatusCondition() {

  }
}
