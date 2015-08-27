package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderSearchBean;

import java.util.List;

public interface IOrderCriteria {

  List<Order> getAllByCriteria(OrderSearchBean searchBean);

  int getCountByCriteria(OrderSearchBean searchBean);

}
