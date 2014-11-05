package ru.iozee.easprint.view.orders.builders;

import ru.iozee.easprint.model.orders.OrderNotebook;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.enums.SideEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class NotebookBuilder extends EntityBuilder<OrderNotebook> {

  @Override
  public OrderNotebook buildEntity(OrderDataAggregator aggregator) {
    if (aggregator == null) {
      return null;
    }
    OrderNotebook orderNotebook = new OrderNotebook();

    orderNotebook.setOrderItem(aggregator.getOrderItem());

    orderNotebook.setRootWidth(aggregator.getFormat().getWidth());
    orderNotebook.setRootHeight(aggregator.getFormat().getHeight());

    OrderDataAggregator partAggregator = aggregator.getCover();
    orderNotebook.setCoverMaterial(aggregator.getCover().getMaterial());
    orderNotebook.setCoverFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderNotebook.setCoverBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderNotebook.setCoverLamination(partAggregator.getLamination());

    partAggregator = aggregator.getBlock();
    orderNotebook.setBlockMaterial(partAggregator.getMaterial());
    orderNotebook.setBlockPageCount(partAggregator.getPageCount());

    partAggregator = aggregator.getCoverBack();
    orderNotebook.setCoverBackMaterial(partAggregator.getMaterial());
    orderNotebook.setCoverBackFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderNotebook.setCoverBackBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderNotebook.setCoverBackLamination(partAggregator.getLamination());

    return orderNotebook;
  }
}
