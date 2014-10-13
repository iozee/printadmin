package ru.iozee.easprint.view.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public abstract class EntityBuilder<Entity extends CommonEntity> {

  protected abstract Entity buildEntity(OrderDataAggregator aggregator);

}
