package ru.iozee.easprint.view.orders.creators;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public interface ICreator<Entity extends CommonEntity> {

  Entity create(OrderDataAggregator aggregator);

}
