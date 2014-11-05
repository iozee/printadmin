package ru.iozee.easprint.view;

import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.utils.OrderUtils;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderMB {

  private Order order;

  @Resource
  private OrderService orderService;

  private OrderItem orderItem;

  @Resource
  private OrderItemService orderItemService;

  private LazyDataModel<Order> lazyDataModel;

  private TimelineModel allOrdersTimeline;

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public LazyDataModel<Order> getLazyDataModel() {
    if (lazyDataModel == null && orderService != null) {
      lazyDataModel = new LazyDataModel<Order>() {
        @Override
        public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          List<Order> result = orderService.getAllByCriteria(new DataGridSortWrapper(first, pageSize, sortField, sortOrder, filters, Order.class));
          lazyDataModel.setRowCount(orderService.getAllCount());
          return result;
        }
      };
    }
    return lazyDataModel;
  }

  public void setLazyDataModel(LazyDataModel<Order> lazyDataModel) {
    this.lazyDataModel = lazyDataModel;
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

  public int getInWorkOrdersCount() {
    return orderService.getOrdersCountByStatus(OrderStatusEnum.IN_WORK);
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

  public void setOrderItemStatusNew() {
    setOrderItemStatus(OrderItemStatusEnum.NEW);
  }

  public void setOrderItemStatusInWork() {
    setOrderItemStatus(OrderItemStatusEnum.IN_WORK);
  }

  public void setOrderItemStatusComplete() {
    setOrderItemStatus(OrderItemStatusEnum.COMPLETE);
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
}