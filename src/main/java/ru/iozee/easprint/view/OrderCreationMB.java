package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.orders.utils.OrderItemBuilderFactory;
import ru.iozee.easprint.service.orders.utils.OrderUtils;

import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@Named
@ViewScoped
public class OrderCreationMB implements Serializable {

  private static final Logger LOG = LoggerFactory.getLogger(OrderCreationMB.class);

  @Inject
  private OrderService orderService;

  @Inject
  private OrderItemService orderItemService;

  private TimelineModel allOrdersTimeline;

  private int orderWizardStep = 1;

  private Order order;

  private OrderItem orderItem;

  private List<OrderItem> orderItemList;

  public void initForOrderCreation() {
    orderItemList = new ArrayList<OrderItem>();
    order = new Order();
    orderItem = null;
    orderWizardStep = 1;
    servicesForTabView = null;
    activeSubService = null;
  }

  public void initForOrderEdit() {
    servicesForTabView = null;
    initServicesForTabView(orderItem);
  }

  /**
   * Init for adding positions to existing order
   */
  public void initForAddingOrderItem() {
    orderItemList = null;
    orderWizardStep = 1;
    orderItem = null;
    servicesForTabView = null;
    activeSubService = null;
  }

  // active subservice tab
  private Service activeSubService;

  private List<Service> servicesForTabView;

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public List<Material> getAllMaterials() {
    return orderService.getAllMaterials();
  }

  public List<Lamination> getAllLaminations() {
    return orderService.getAllLaminations();
  }

  public List<OrderItem> getOrderItemList() {
    return orderItemList;
  }

  public void setOrderItemList(List<OrderItem> orderItemList) {
    this.orderItemList = orderItemList;
  }

  public int getOrderWizardStep() {
    return orderWizardStep;
  }

  public void wizardStep1() {
    orderWizardStep = 1;
  }

  /**
   * transition to step 2
   */
  public void wizardStep2(Service orderItemService) {
    orderItem = OrderItemBuilderFactory.createOrderItemByService(order, orderItemService);
    // need to re-initForOrderCreation subservices tabs when adding item
    initForOrderEdit();
    orderWizardStep = 2;
  }

  /**
   * transition to step 3
   */
  private void wizardStep3() {
    orderWizardStep = 3;
    orderItemList.add(orderItem);
  }

  public void orderCheckout() {
    wizardStep3();
  }

  public void cancelItemAddition() {
    throw new UnsupportedOperationException();
  }

  public void createOrder() {
    try {
      orderService.create(order, orderItemList);
      ViewUtils.showMessage("Заказ номер " + order.getOrderId() + " успешно создан");
      RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide(); formEdited = false;");
    } catch (Exception e) {
      LOG.error(e.getMessage(), e);
      ViewUtils.showError();
    }
  }

  public boolean isOrderEmpty() {
    return orderItemList == null || orderItemList.isEmpty();
  }

  public List<Service> getServicesForTabView() {
    return getServicesForTabViewWithExistingOrderItem();
  }

  public List<Service> getServicesForTabViewWithExistingOrderItem() {
    if (servicesForTabView != null) {
      return servicesForTabView;
    }
    initServicesForTabView(orderItem);
    return servicesForTabView;
  }

  /**
   * инитим вкладки - шаги создания позиции заказа для выбранной услуги на шаге 2
   */
  private void initServicesForTabView(OrderItem orderItem) {
    Set<Service> subServices = orderItem.getService().getSubServices();
    if (subServices.isEmpty()) {
      activeSubService = orderItem.getService();
      return;
    }
    List<Service> resultList = new ArrayList<Service>(subServices.size() + 1);
    resultList.add(orderItem.getService());
    resultList.addAll(subServices);
    servicesForTabView = resultList;
    activeSubService = servicesForTabView.get(0);
  }

  public Service getActiveSubService() {
    return activeSubService;
  }

  public void setActiveSubService(Service activeSubService) {
    this.activeSubService = activeSubService;
  }

  public Service getNextSubService() {
    int activeSubServiceIndex = getServicesForTabView().indexOf(activeSubService);
    int lastindex = getServicesForTabView().size() - 1;
    if (activeSubServiceIndex < lastindex) {
      return getServicesForTabView().get(activeSubServiceIndex + 1);
    }
    throw new IllegalStateException();
  }

  public Service getPreviousSubService() {
    int activeSubServiceIndex = getServicesForTabView().indexOf(activeSubService);
    if (activeSubServiceIndex > 0) {
      return getServicesForTabView().get(activeSubServiceIndex - 1);
    }
    throw new IllegalStateException();
  }

  public boolean isSubServiveFirst() {
    return activeSubService == getServicesForTabView().get(0);
  }

  public boolean isSubServiveLast() {
    return activeSubService == getServicesForTabView().get(getServicesForTabView().size() - 1);
  }

  public void goToPreviousTab() {
    if (!isSubServiveFirst()) {
      activeSubService = getPreviousSubService();
    } else {
      throw new IllegalStateException("Error going to previous subservice: subservice " + activeSubService + " is already first.");
    }
  }

  public void goToNextTab() {
    if (!isSubServiveLast()) {
      activeSubService = getNextSubService();
    } else {
      throw new IllegalStateException("Error going to next subservice: subservice " + activeSubService + " is already last.");
    }
  }

  public void deleteOrderItem() {
    String orderItemServiceName = orderItem.getService().getName();
    orderItemService.delete(orderItem);
    ViewUtils.showMessage("Позиция " + orderItemServiceName + " удалена из заказа " + order.getOrderId());
  }

  public List<OrderStatus> getAllOrderStatuses() {
    return orderService.getAllStatuses();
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

  public int getAllOrdersCount() {
    return orderService.getAllCount();
  }

  public int getNewOrdersCount() {
    return orderService.getOrdersCountByStatus(OrderStatusEnum.NEW);
  }

  public int getCompleteOrdersCount() {
    return orderService.getOrdersCountByStatus(OrderStatusEnum.COMPLETE);
  }

  public void deleteOrder() {
    String orderId = order.getOrderId();
    orderService.delete(order);
    ViewUtils.showMessage("Заказ номер " + orderId + " успешно удален");
  }

  public List<OrderItem> getSortedOrderItems() {
    return OrderUtils.getSortedOrderItemList(order.getOrderItems());
  }

  public void updateOrderItem() {
    try {
      orderItemService.update(orderItem);
      ViewUtils.changesSavedMessage();
    } catch (Exception e) {
      ViewUtils.showError();
    }
  }

  public void addOrderItemToExistingOrder() {
    orderItemService.addOrderItem(orderItem);
    ViewUtils.showMessage("Позиция успешно добавлена к заказу " + order.getOrderId());
    RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide(); formEdited = false;");
  }

  public OrderStatus getOrderStatusByCode(String code) {
    return orderService.getStatusByCode(code);
  }
}