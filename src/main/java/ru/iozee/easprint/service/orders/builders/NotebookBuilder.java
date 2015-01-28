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
    orderItem.setWidth(aggregator.getFormat().getWidth());
    orderItem.setHeight(aggregator.getFormat().getHeight());

    OrderDataAggregator partAggregator = aggregator.getCover();
    orderItem.setCoverMaterial(partAggregator.getMaterial());
    orderItem.setCoverFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderItem.setCoverBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderItem.setCoverLamination(partAggregator.getLamination());

    partAggregator = aggregator.getBlock();
    orderItem.setBlockMaterial(partAggregator.getMaterial());
    orderItem.setPageCount(partAggregator.getPageCount());

    partAggregator = aggregator.getCoverBack();
    orderItem.setCoverBackMaterial(partAggregator.getMaterial());
    orderItem.setCoverBackFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    orderItem.setCoverBackBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    orderItem.setCoverBackLamination(partAggregator.getLamination());
  }

  @Override
  public void fillAggregator(OrderDataAggregator aggregator, OrderNotebook orderItem) {
    aggregator.getFormat().setWidth(orderItem.getWidth());
    aggregator.getFormat().setHeight(orderItem.getHeight());

    OrderDataAggregator partAggregator = aggregator.getCover();
    partAggregator.setMaterial(orderItem.getCoverMaterial());

  }

}
