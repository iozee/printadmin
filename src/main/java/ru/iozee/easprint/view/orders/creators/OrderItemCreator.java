package ru.iozee.easprint.view.orders.creators;

import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class OrderItemCreator {

  private ICreator creator;

  private OrderDataAggregator aggregator;

  public OrderItemCreator(OrderDataAggregator aggregator) {
    this.aggregator = aggregator;
    creator = getCreator(aggregator);
  }

  private ICreator getCreator(OrderDataAggregator aggregator) {
    switch (ServiceEnum.getByValue(aggregator.getService().getCode())) {
      case NOTEBOOK:
        return new NotebookCreator();
      default:
        throw new IllegalArgumentException();
    }
  }

  public void create() {
    creator.create(aggregator);
  }
}
