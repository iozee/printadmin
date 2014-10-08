package ru.iozee.easprint.view.orders.creators;

import ru.iozee.easprint.model.orders.OrderNotebook;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class NotebookCreator implements ICreator<OrderNotebook> {
  @Override
  public OrderNotebook create(OrderDataAggregator aggregator) {
    OrderNotebook orderNotebook = new OrderNotebook();
    orderNotebook.setRootWidth(aggregator.getFormat().getWidth());
    orderNotebook.setRootHeight(aggregator.getFormat().getHeight());
    orderNotebook.setCoverMaterial(aggregator.getCover().getMaterial());
    orderNotebook.setCoverFacePrint(aggregator.getCover().getPrintWork());
    return orderNotebook;
  }
}
