package ru.iozee.easprint.dao;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.common.dao.CriteriaDao;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderCriteria;

public interface OrderDao extends CommonDao<Order>, CriteriaDao<Order, OrderCriteria> {
}
