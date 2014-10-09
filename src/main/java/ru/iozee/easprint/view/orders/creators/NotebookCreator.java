package ru.iozee.easprint.view.orders.creators;

import ru.iozee.easprint.model.orders.OrderNotebook;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.enums.Side;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class NotebookCreator extends ICreator<OrderNotebook> {

  @Override
  public OrderNotebook create(OrderDataAggregator aggregator) {
    if (aggregator == null) {
      return null;
    }
    OrderNotebook orderNotebook = new OrderNotebook();
    orderNotebook.setRootWidth(aggregator.getFormat().getWidth());
    orderNotebook.setRootHeight(aggregator.getFormat().getHeight());
    orderNotebook.setCoverMaterial(aggregator.getCover().getMaterial());
    orderNotebook.setCoverFacePrint(new PrintWorkCreator(Side.FACE).create(aggregator.getCover()));
    orderNotebook.setCoverBackPrint(new PrintWorkCreator(Side.BACK).create(aggregator.getCover()));

    return orderNotebook;
  }
}
