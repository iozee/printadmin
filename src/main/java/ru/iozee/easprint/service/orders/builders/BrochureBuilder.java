package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.enums.SideEnum;
import ru.iozee.easprint.model.orders.OrderBrochure;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class BrochureBuilder extends EntityBuilder<OrderBrochure> {

  @Override
  public void fillOrderItem(OrderDataAggregator aggregator, OrderBrochure orderItem) {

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
  public void fillAggregator(OrderDataAggregator aggregator, OrderBrochure orderItem) {

  }

}
