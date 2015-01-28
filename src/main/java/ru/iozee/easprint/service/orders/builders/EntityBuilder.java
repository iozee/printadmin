package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

import java.lang.reflect.ParameterizedType;

/**
 * Interface for populating order item with data from aggregator
 *
 * @author izerenev
 *         Date: 07.10.2014
 */
public abstract class EntityBuilder<OrderItemEntity extends OrderItem> implements PlainBuilder<OrderItemEntity> {

  /*
  Used in order creation
   */
  @SuppressWarnings("unchecked")
  public final OrderItemEntity buildEntity(OrderDataAggregator aggregator) throws Exception {
    OrderItemEntity emptyOrderItem = aggregator.getOrderItem().getId() == 0 ? getEmptyOrderItem() : (OrderItemEntity) aggregator.getOrderItem();
    fillOrderItemCommonParams(aggregator, emptyOrderItem);
    fillOrderItem(aggregator, emptyOrderItem);
    return emptyOrderItem;
  }

  /*
  Used in order view/editing
   */
  @Override
  public final OrderDataAggregator buildAggregator(OrderItemEntity orderItem) {
    OrderDataAggregator aggregator = new OrderDataAggregator(orderItem);
    fillAggregatorCommonParams(orderItem, aggregator);
    fillAggregator(aggregator, orderItem);
    return aggregator;
  }

  protected void fillAggregatorCommonParams(OrderItemEntity orderItem, OrderDataAggregator aggregator) {
    aggregator.setCost(orderItem.getCost());
    aggregator.setAmount(orderItem.getAmount());
  }

  private void fillOrderItemCommonParams(OrderDataAggregator aggregator, OrderItemEntity emptyOrderItem) {
    emptyOrderItem.setStatus(aggregator.getOrderItem().getStatus());
    emptyOrderItem.setCost(aggregator.getCost());
    emptyOrderItem.setAmount(aggregator.getAmount());
    emptyOrderItem.setService(aggregator.getOrderItem().getService());
    emptyOrderItem.setOrder(aggregator.getOrderItem().getOrder());
  }

  public abstract void fillOrderItem(OrderDataAggregator aggregator, OrderItemEntity orderItem);

  public abstract void fillAggregator(OrderDataAggregator aggregator, OrderItemEntity orderItem);

  @SuppressWarnings("unchecked")
  private OrderItemEntity getEmptyOrderItem() throws IllegalAccessException, InstantiationException {
    // hack to get the generic class
    Class<OrderItemEntity> entityClass = (Class<OrderItemEntity>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    return entityClass.newInstance();
  }

}
