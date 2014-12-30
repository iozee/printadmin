package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderLeaflet;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class LeafletBuilder implements EntityBuilder<OrderLeaflet> {

  @Override
  public OrderLeaflet buildEntity(OrderDataAggregator aggregator) {

    if (aggregator == null) {
      return null;
    }

    OrderLeaflet order = new OrderLeaflet();

    order.setMaterial(aggregator.getMaterial());

    order.setWidth(aggregator.getFormat().getWidth());

    order.setHeight(aggregator.getFormat().getHeight());

    return order;
  }

  @Override
  public OrderDataAggregator buildAggregator(OrderLeaflet order) {
    return null;
  }
}
