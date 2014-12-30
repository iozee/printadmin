package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderVisitingCard;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class VisitingCardBuilder implements EntityBuilder<OrderVisitingCard> {

  @Override
  public OrderVisitingCard buildEntity(OrderDataAggregator aggregator) {

    if (aggregator == null) {
      return null;
    }

    OrderVisitingCard order = new OrderVisitingCard();

    order.setOrderItem(aggregator.getOrderItem());

    order.setMaterial(aggregator.getMaterial());

    order.setWidth(aggregator.getFormat().getWidth());

    order.setHeight(aggregator.getFormat().getHeight());

    return order;
  }

  @Override
  public OrderDataAggregator buildAggregator(OrderVisitingCard order) {
    return null;
  }
}
