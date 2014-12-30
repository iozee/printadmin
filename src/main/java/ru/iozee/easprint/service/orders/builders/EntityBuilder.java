package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * Interface for populating order item with data from aggregator
 *
 * @author izerenev
 *         Date: 07.10.2014
 */
public interface EntityBuilder<Entity extends CommonEntity> {

  Entity buildEntity(OrderDataAggregator aggregator);

  OrderDataAggregator buildAggregator(Entity order);

}
