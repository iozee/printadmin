package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderBanner;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class BannerBuilder implements EntityBuilder<OrderBanner> {

  @Override
  public OrderBanner buildEntity(OrderDataAggregator aggregator) {
    if (aggregator == null) {
      return null;
    }
    OrderBanner order = new OrderBanner();

    order.setOrderItem(aggregator.getOrderItem());

    order.setMaterial(aggregator.getMaterial());

    order.setWidth(aggregator.getFormat().getWidth());

    order.setHeight(aggregator.getFormat().getHeight());

    return order;
  }

  @Override
  public OrderDataAggregator buildAggregator(OrderBanner order) {
    return null;
  }
}
