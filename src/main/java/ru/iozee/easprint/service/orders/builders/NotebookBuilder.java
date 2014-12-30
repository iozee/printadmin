package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.orders.OrderNotebook;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.enums.SideEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class NotebookBuilder implements EntityBuilder<OrderNotebook> {

  @Override
  public OrderNotebook buildEntity(OrderDataAggregator aggregator) {
    if (aggregator == null) {
      return null;
    }
    OrderNotebook order = new OrderNotebook();

    order.setOrderItem(aggregator.getOrderItem());

    order.setRootWidth(aggregator.getFormat().getWidth());
    order.setRootHeight(aggregator.getFormat().getHeight());

    OrderDataAggregator partAggregator = aggregator.getCover();
    order.setCoverMaterial(aggregator.getCover().getMaterial());
    order.setCoverFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    order.setCoverBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    order.setCoverLamination(partAggregator.getLamination());

    partAggregator = aggregator.getBlock();
    order.setBlockMaterial(partAggregator.getMaterial());
    order.setBlockPageCount(partAggregator.getPageCount());

    partAggregator = aggregator.getCoverBack();
    order.setCoverBackMaterial(partAggregator.getMaterial());
    order.setCoverBackFacePrint(new PrintWorkBuilder(SideEnum.FACE).buildEntity(partAggregator));
    order.setCoverBackBackPrint(new PrintWorkBuilder(SideEnum.BACK).buildEntity(partAggregator));
    order.setCoverBackLamination(partAggregator.getLamination());

    return order;
  }

  @Override
  public OrderDataAggregator buildAggregator(OrderNotebook order) {
    OrderDataAggregator aggregator = new OrderDataAggregator(order.getOrderItem());

    aggregator.setCost(order.getOrderItem().getCost());
    aggregator.getFormat().setWidth(order.getRootWidth());
    aggregator.getFormat().setHeight(order.getRootHeight());

    return aggregator;
  }
}
