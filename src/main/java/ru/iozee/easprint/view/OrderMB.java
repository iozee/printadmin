package ru.iozee.easprint.view;

import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.orders.builders.EntityBuilder;
import ru.iozee.easprint.service.orders.builders.EntityBuilderFactory;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.service.orders.utils.OrderUtils;

import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@Named
@ViewScoped
public class OrderMB implements Serializable {

  @Inject
  private OrderService orderService;

  @Inject
  private OrderItemService orderItemService;

  private Order order;

  private OrderItem orderItem;

  private TimelineModel allOrdersTimeline;

  private OrderDataAggregator aggregator;

  protected static final Logger log = LoggerFactory.getLogger(OrderMB.class);

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public TimelineModel getAllOrdersTimeline() {
    if (allOrdersTimeline == null) {
      allOrdersTimeline = new TimelineModel();
      for (Order order : orderService.getAll()) {
        allOrdersTimeline.add(new TimelineEvent(order.getOrderId(), order.getTimeCreated()));
      }
    }
    return allOrdersTimeline;
  }

  public List<Order> getOrdersByClient(Client client) {
    return orderService.getOrdersByClient(client);
  }

  public List<OrderStatus> getAllOrderStatuses() {
    return orderService.getAllStatuses();
  }

  public List<OrderItemStatus> getAllOrderItemStatuses() {
    return orderItemService.getAllStatuses();
  }

  public int getAllOrdersCount() {
    return orderService.getAllCount();
  }

  public int getNewOrdersCount() {
    return orderService.getOrdersCountByStatus(OrderStatusEnum.NEW);
  }

  public int getCompleteOrdersCount() {
    return orderService.getOrdersCountByStatus(OrderStatusEnum.COMPLETE);
  }

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  private void setOrderItemStatus(OrderItemStatusEnum itemStatus) {
    if (orderItem == null) {
      ViewUtils.showError();
      return;
    }
    if (orderItem.getStatus().getCode().equals(itemStatus.getCode())) {
      ViewUtils.showError("Позиция заказа уже в статусе \"" + itemStatus.getName() + "\"");
      return;
    }
    orderItemService.setStatus(itemStatus, orderItem);
    ViewUtils.changesSavedMessage();
  }

  public void deleteOrder() {
    ViewUtils.changesSavedMessage();
  }

  public List<OrderItem> getSortedOrderItems() {
    return OrderUtils.getSortedOrderItemList(order.getOrderItems());
  }

  public void updateOrder() {
    orderService.update(order);
    ViewUtils.changesSavedMessage();
  }

  public void updateOrderItem() {
    try {
      orderItemService.update(aggregator);
      ViewUtils.showMessage("Позиция заказа изменена");
    } catch (Exception e) {
      log.error(e.getMessage(), e);
      ViewUtils.showError();
    }
  }

  @SuppressWarnings("unchecked")
  public void populateAggregator() {
    EntityBuilder entityBuilder = EntityBuilderFactory.getBuilderByService(ServiceEnum.valueOf(orderItem.getService().getCode()));
    aggregator = entityBuilder.buildAggregator(orderItem);
  }

  @SuppressWarnings("unchecked")
  public OrderDataAggregator getPopulatedAggregator() {
    return aggregator;
  }
}