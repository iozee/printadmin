package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.context.RequestContext;
import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.work.OrderDataAggregator;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.math.BigDecimal;
import java.util.*;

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

  @Qualifier("orderItemServiceImpl")
  @Resource
  private OrderItemService orderItemService;

  private LazyDataModel<Order> lazyDataModel;

  private TimelineModel allOrdersTimeline;

  private TimelineModel clientOrdersTimeline;

  private Client client;

  private List<OrderItem> orderItemList = new ArrayList<OrderItem>();

  private int orderWizardStep;

  private Service service;

  private OrderDataAggregator orderDataAggregator;

  public Order getOrder() {
    if (order == null) {
      order = orderService.getFirstOrder();
    }
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public void reset() {
/*    try {
      Thread.sleep(1000 * 5);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }*/
    orderWizardStep = 0;
    order = new Order();
    client = null;
    order.setOrderId(orderService.getNewOrderId());
    resetOrderItem();
    orderItemList.clear();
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
      ViewUtils.showError();
      return;
    }
    for (OrderItem orderItem : order.getOrderItems()) {
      orderItemService.delete(orderItem);
    }
    orderService.delete(order);
    ViewUtils.showMessage("Заказ удален");
  }

  public void updateOrder() {
    if (order == null) {
      ViewUtils.showError();
      return;
    }
    orderService.update(order);
    ViewUtils.showMessage("Изменения сохранены");
    RequestContext.getCurrentInstance().execute("formEdited = false;");
  }

  public void createOrder() {
    if (order == null) {
      ViewUtils.showError();
      return;
    }
    if (orderItemList.isEmpty()) {
      ViewUtils.showError("Для создания заказа необходимо добавить позиции");
      return;
    }
    //orderService.create(order, orderItemList);
    orderItemList.clear();
    RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide(); formEdited = false;");
    ViewUtils.showMessage("Заказ " + order.getOrderId() + " добавлен");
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

  public void createOrderItem() {
    orderItem.setOrder(order);
    orderItemList.add(orderItem);
    order = orderItem.getOrder();
    resetOrderItem();
    RequestContext.getCurrentInstance().execute("PF('addOrderItemDialog').hide();");
    ViewUtils.showMessage("Позиция добавлена в заказ");
  }

  public void updateOrderItem() {
    if (orderItem == null) {
      ViewUtils.showError();
      return;
    }
    orderItemService.update(orderItem);
    order = orderItem.getOrder();
    ViewUtils.showMessage("Изменения сохранены");
    RequestContext.getCurrentInstance().execute("formEdited = false;");
  }

  public OrderItem getOrderItem() {
    if (orderItem == null) {
      resetOrderItem();
    }
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public void resetOrderItem() {
    orderItem = new OrderItem();
    orderItem.setCost(BigDecimal.ZERO);
  }

  public void deleteOrderItem() {
    orderItemService.delete(orderItem);
    order = orderItem.getOrder();
    ViewUtils.showMessage("Позиция удалена из заказа");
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

  public TimelineModel getClientOrdersTimeline() {
    if (clientOrdersTimeline == null) {
      clientOrdersTimeline = new TimelineModel();
      for (Order order : orderService.getAll()) {
        clientOrdersTimeline.add(new TimelineEvent(order.getClient().getName(), order.getTimeCreated()));
      }
    }
    return clientOrdersTimeline;
  }

  public List<Order> getOrdersByClient(Client client) {
    return orderService.getOrdersByClient(client);
  }

  public List<OrderStatus> getAllOrderStatuses() {
    return orderService.getAllStatuses();
  }

  public OrderStatus getOrderStatusByName(String s) {
    return orderService.getStatusByName(s);
  }

  public OrderItemStatus getOrderItemStatusByName(String s) {
    return orderItemService.getStatusByName(s);
  }

  public List<OrderItemStatus> getAllOrderItemStatuses() {
    return orderItemService.getAllStatuses();
  }

  public void setOrderItemStatus(String status) {
    if (orderItem == null) {
      ViewUtils.showError();
      return;
    }
    if (orderItem.getStatus().getCode().equals(status)) {
      return;
    }
    orderItemService.setStatus(status, orderItem);
    order = orderItem.getOrder();
    String message;
    if (status.equals(EAPrintConsts.OrderItemStatusCode.COMPLETE)) {
      message = "Позиция заказа выполнена";
    } else {
      message = "Статус позиции заказа изменен";
    }
    ViewUtils.showMessage(message);
  }

  public void showOrderDialog() {
    String orderId = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("orderId");
    if (!Strings.isNullOrEmpty(orderId)) {
      Order linkedOrder = orderService.getOrderById(Integer.valueOf(orderId));
      if (linkedOrder != null) {
        order = linkedOrder;
        RequestContext.getCurrentInstance().update(":orderForm:orderDialog");
        RequestContext.getCurrentInstance().execute("PF('orderDialog').show();");
      } else {
        ViewUtils.showMessage("Заказ не найден по ссылке");
      }
    }
  }

  public int getAllOrdersCount() {
    return orderService.getAllCount();
  }

  public int getNewOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.NEW);
  }

  public int getInWorkOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.IN_WORK);
  }

  public int getCompleteOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.COMPLETE);
  }

  public List<OrderItem> getOrderItemList() {
    return orderItemList;
  }

  public void setOrderItemList(List<OrderItem> orderItemList) {
    this.orderItemList = orderItemList;
  }

  public BigDecimal getOrderItemPrice(int price, double amount) {
    return new BigDecimal(amount).multiply(new BigDecimal(price));
  }

  public int getOrderWizardStep() {
    return orderWizardStep;
  }

  public void setOrderWizardStep(int orderWizardStep) {
    this.orderWizardStep = orderWizardStep;
  }

  public void loadWorksWizardStep() {
    orderWizardStep++;
  }

  public void prevWizardStep() {
    orderWizardStep--;
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
    orderDataAggregator = new OrderDataAggregator(service, orderService);
  }

  public OrderDataAggregator getOrderDataAggregator() {
    return orderDataAggregator;
  }

  public void setOrderDataAggregator(OrderDataAggregator orderDataAggregator) {
    this.orderDataAggregator = orderDataAggregator;
  }

  public List<Material> getAllMaterials() {
    return orderService.getAllMaterials();
  }

  public Material getMaterialByName(String name) {
    return orderService.getMaterialByName(name);
  }
}