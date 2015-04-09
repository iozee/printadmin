package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

public interface IOrderCriteria extends ICommonCriteria<Order> {

  IOrderCriteria addOrderIdCondition(String orderId);

  IOrderCriteria addClientCondition(Client client);

  IOrderCriteria addServicesCondition(Collection<Service> services);

  IOrderCriteria addDateBetweenCondition(Date startDate, Date endDate);

  IOrderCriteria addStartDateCondition(Date startDate);

  IOrderCriteria addEndDateCondition(Date endDate);

  IOrderCriteria addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo);

  IOrderCriteria addCostFromCondition(BigDecimal costFrom);

  IOrderCriteria addCostToCondition(BigDecimal costTo);

  IOrderCriteria addNewStatusCondition();

  IOrderCriteria addInWorkStatusCondition();

  IOrderCriteria addCompleteStatusCondition();

}
