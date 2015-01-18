package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderBanner;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class BannerBuilder extends EntityBuilder<OrderBanner> {

  @Override
  public void fillOrderItem(OrderDataAggregator aggregator, OrderBanner orderItem) {
    orderItem.setMaterial(aggregator.getMaterial());
    orderItem.setWidth(aggregator.getFormat().getWidth());
    orderItem.setHeight(aggregator.getFormat().getHeight());
  }

  @Override
  public void fillAggregator(OrderDataAggregator aggregator, OrderBanner orderItem) {

  }

}
