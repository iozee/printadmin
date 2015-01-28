package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.service.orders.utils.OrderItemFactory;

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

  private int orderWizardStep = 1;

  private Order order;

  private OrderItem orderItem;

  // OrderItem is abstract, so we can't construct it until we get a Service
  private Service orderItemService;

  private List<OrderItem> orderItemList;

  public void init() {
    orderItemList = new ArrayList<OrderItem>();
    order = new Order();
    orderItem = null;
    orderWizardStep = 1;
    servicesForTabView = null;
    activeSubService = null;
    orderItemService = null;
  }

  // active subservice tab
  private Service activeSubService;

  private List<Service> servicesForTabView;

  private OrderDataAggregator aggregatorToDelete;

  public OrderDataAggregator getAggregatorToDelete() {
    return aggregatorToDelete;
  }

  public void setAggregatorToDelete(OrderDataAggregator aggregatorToDelete) {
    this.aggregatorToDelete = aggregatorToDelete;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public OrderItem getOrderItem() {
    return orderItem;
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

  public Service getOrderItemService() {
    return orderItemService;
  }

  public void setOrderItemService(Service orderItemService) {
    this.orderItemService = orderItemService;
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
  public void wizardStep2() {
    orderItem = OrderItemFactory.createOrderItemByService(orderItemService);
    orderItemList.add(orderItem);
    // need to re-init subservices tabs when adding item
    initServicesForTabView();
    orderWizardStep = 2;
  }

  /**
   * transition to step 3
   */
  private void wizardStep3() {
    orderWizardStep = 3;
  }

  public void orderCheckout() {
    wizardStep3();
  }

  public void cancelItemAddition() {
    //aggregatorList.remove(orderItem);
    throw new UnsupportedOperationException();
    //wizardStep3();
  }

  public void createOrder() {
    try {
      orderService.create(order, orderItemList);
      ViewUtils.showMessage("Заказ № " + order.getOrderId() + " успешно создан");
      RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide(); formEdited = false;");
    } catch (Exception e) {
      LOG.error(e.getMessage(), e);
      ViewUtils.showError();
    }
  }

  public boolean isOrderEmpty() {
    // simple service
    if (orderItemService == null) {
      return true;
    }
    if (orderItemService.getSubServices().isEmpty()) {
      return orderItemList.isEmpty();
    }
    // service with subservices
    return orderItemList.size() == 1;
  }

  public List<Service> getServicesForTabView() {
    return getServicesForTabViewWithExistingOrderItem();
  }

  public List<Service> getServicesForTabViewWithExistingOrderItem() {
    if (servicesForTabView != null) {
      return servicesForTabView;
    }
    initServicesForTabView();
    return servicesForTabView;
  }

  /**
   * инитим вкладки - шаги создания позиции заказа для выбранной услуги на шаге 2
   */
  private void initServicesForTabView() {
    Set<Service> subServices = orderItemService.getSubServices();
    if (subServices.isEmpty()) {
      activeSubService = orderItemService;
      return;
    }
    List<Service> resultList = new ArrayList<Service>(subServices.size() + 1);
    resultList.add(orderItemService);
    resultList.addAll(subServices);
    servicesForTabView = resultList;
    activeSubService = servicesForTabView.get(0);
  }

  public Service getActiveSubService() {
    return activeSubService;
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
    throw new UnsupportedOperationException();
  }
}