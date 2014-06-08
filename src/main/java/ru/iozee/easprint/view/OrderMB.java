package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.event.FlowEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;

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

  private LazyDataModel<Order> lazyDataModel;

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }

  private Client client;

  public Order getOrder() {
    if (order == null) {
      order = new Order();
    }
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public void resetEntity() {
    order = new Order();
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

  public int getRowCount() {
    return orderService.getAllCount();
  }

  public void setLazyDataModel(LazyDataModel<Order> lazyDataModel) {
    this.lazyDataModel = lazyDataModel;
  }

  public void deleteOrder() {
    if (order == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    orderService.delete(order);
    ViewUtils.showMessage("Информация о заказе удалена");
  }

  public void updateOrder() {
    if (order == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    orderService.update(order);
    ViewUtils.showMessage("Изменения сохранены");
  }

  public void createOrder() {
    if (order == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    orderService.update(order);
    RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide();");
    ViewUtils.showMessage("Заказ добавлен в базу данных");
  }

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  /*
  ORDER ITEM
   */

  @Resource
  private OrderItemService orderItemService;

  private OrderItem orderItem;

  public void createOrderItem() {
    orderItem.setOrder(order);
    orderItemService.create(orderItem);
    resetOrderItem();
    RequestContext.getCurrentInstance().execute("PF('addOrderItemDialog').hide();");
    ViewUtils.showMessage("Позиция добавлена в заказ");
  }

  public OrderItemService getOrderItemService() {
    return orderItemService;
  }

  public void setOrderItemService(OrderItemService orderItemService) {
    this.orderItemService = orderItemService;
  }

  public OrderItem getOrderItem() {
    if (orderItem == null) {
      orderItem = new OrderItem();
    }
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public void resetOrderItem() {
    orderItem = new OrderItem();
  }

  public String wizardProcess(FlowEvent event) {
    if ("orderClient".equals(event.getOldStep())) {
      if (order == null) {
        ViewUtils.showMessage("Произошла ошибка");
        return event.getOldStep();
      }
      orderService.create(order);
    }
    return event.getNewStep();
  }

  public void deleteOrderItem() {
    orderItemService.delete(orderItem);
    ViewUtils.showMessage("Позиция удалена из заказа");
  }
}
