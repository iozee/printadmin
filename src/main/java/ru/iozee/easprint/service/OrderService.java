package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Order;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface OrderService extends CrudService<Order>, LazyViewService<Order> {
}
