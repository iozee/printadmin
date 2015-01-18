package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderVisitingCard;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class VisitingCardBuilder extends EntityBuilder<OrderVisitingCard> {

  @Override
  public void fillOrderItem(OrderDataAggregator aggregator, OrderVisitingCard orderItem) {
    orderItem.setMaterial(aggregator.getMaterial());
    orderItem.setWidth(aggregator.getFormat().getWidth());
    orderItem.setHeight(aggregator.getFormat().getHeight());
  }

  @Override
  public void fillAggregator(OrderDataAggregator aggregator, OrderVisitingCard orderItem) {

  }
}
