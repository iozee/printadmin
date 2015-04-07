package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;
import ru.iozee.easprint.model.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

public interface IOrderCriteria extends ICommonCriteria<Order> {

  void addOrderIdCondition(String orderId);

  void addClientCondition(Client client);

  void addServicesCondition(Collection<Service> services);

  void addDateBetweenCondition(Date startDate, Date endDate);

  void addStartDateCondition(Date startDate);

  void addEndDateCondition(Date endDate);

  void addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo);

  void addCostFromCondition(BigDecimal costFrom);

  void addCostToCondition(BigDecimal costTo);

  void addStatusCondition(OrderStatus status);

  void addNewStatusCondition();

  void addInWorkStatusCondition();

  void addCompleteStatusCondition();

}
