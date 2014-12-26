package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public abstract class EntityBuilder<Entity extends CommonEntity> {

  protected abstract Entity buildEntity(OrderDataAggregator aggregator);

}
