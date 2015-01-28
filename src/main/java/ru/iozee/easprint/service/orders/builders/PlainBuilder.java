package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 13.01.2015
 */
public interface PlainBuilder<Entity extends CommonEntity> {

  /*
    Used in order creation
    */
  Entity buildEntity(OrderDataAggregator aggregator) throws Exception;

  /*
    Used in order view/editing
    */
  OrderDataAggregator buildAggregator(Entity orderItem);
}