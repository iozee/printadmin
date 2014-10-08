package ru.iozee.easprint.view.orders.creators;

import ru.iozee.easprint.model.OrderPrint;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 08.10.2014
 */
public class PrintWorkCreator implements ICreator<OrderPrint> {
  @Override
  public OrderPrint create(OrderDataAggregator aggregator) {
    return new OrderPrint();
  }
}
