package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 13.01.2015
 */
public interface PlainBuilder<Entity extends CommonEntity> {

  Entity buildEntity(OrderDataAggregator aggregator) throws Exception;

}