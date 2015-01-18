package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.enums.SideEnum;
import ru.iozee.easprint.model.orders.OrderNotebook;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class NotebookBuilder extends EntityBuilder<OrderNotebook> {

  @Override
  public void fillOrderItem(OrderDataAggregator aggregator, OrderNotebook orderItem) {
    orderItem.setRootWidth(aggregator.getFormat().getWidth());
    orderItem.setRootHeight(aggregator.getFormat().getHeight());

    OrderDataAggregator partAggregator = aggregator.getCover();
    orderItem.setCoverMaterial(aggregator.getCover().getMaterial());
    orderItem.setCoverFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderItem.setCoverBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderItem.setCoverLamination(partAggregator.getLamination());

    partAggregator = aggregator.getBlock();
    orderItem.setBlockMaterial(partAggregator.getMaterial());
    orderItem.setBlockPageCount(partAggregator.getPageCount());

    partAggregator = aggregator.getCoverBack();
    orderItem.setCoverBackMaterial(partAggregator.getMaterial());
    orderItem.setCoverBackFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderItem.setCoverBackBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderItem.setCoverBackLamination(partAggregator.getLamination());
  }

  @Override
  public void fillAggregator(OrderDataAggregator aggregator, OrderNotebook orderItem) {
    aggregator.getFormat().setWidth(orderItem.getRootWidth());
    aggregator.getFormat().setHeight(orderItem.getRootHeight());
  }

}
