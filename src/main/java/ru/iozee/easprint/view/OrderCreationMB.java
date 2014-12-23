package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.enums.ProductPartEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import java.math.BigDecimal;
import java.util.*;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
public class OrderCreationMB {

  private static final Logger LOG = LoggerFactory.getLogger(OrderCreationMB.class);

  @ManagedProperty(value = "#{orderService}")
  private OrderService orderService;

  private int orderWizardStep = 1;

  private Order order;

  private OrderItem orderItem;

  private List<OrderItem> orderItemList = new ArrayList<OrderItem>();

  private OrderDataAggregator aggregator;

  // здесь хранится инфа по позициям заказа
  private Map<OrderItem, OrderDataAggregator> aggregatorMap;

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }

  public void resetForNewOrder() {
    init(true);
  }

  public void resetForAddingItems() {
    init(false);
  }

  // active subservice tab
  public Service activeSubService;

  private List<Service> servicesForTabView;

  /**
   * @param newOrder заказ существует или нет
   */
  private void init(boolean newOrder) {
    aggregatorMap = new HashMap<OrderItem, OrderDataAggregator>();
    if (newOrder) {
      order = new Order();
      orderItemList = new ArrayList<OrderItem>();
    } else {
      final Set<OrderItem> orderItems = order.getOrderItems();
      orderItemList = new ArrayList<OrderItem>() {{
        addAll(orderItems);
      }};
      for (OrderItem orderItem : orderItems) {
        aggregatorMap.put(orderItem, null);
      }
    }
    addOrderItem();
  }

  public OrderDataAggregator getAggregator() {
    return aggregator;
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

  public int getOrderWizardStep() {
    return orderWizardStep;
  }

  public void wizardStep21() {
    orderWizardStep = 2;
    if (orderItem.getService() == null) {
      ViewUtils.showError();
      LOG.error("Service is null");
      return;
    }
    aggregator = new OrderDataAggregator(orderItem);
    aggregatorMap.put(orderItem, aggregator);
  }

  public void wizardStep32() {
    orderWizardStep = 3;
  }

  public void wizardStep23() {
    orderWizardStep = 2;
  }

  public void createOrder() {
    try {
      orderService.create(order, aggregatorMap);
      ViewUtils.showMessage("Заказ № " + order.getOrderId() + " успешно создан");
      RequestContext.getCurrentInstance().execute("PF('addOrderDialog').hide(); formEdited = false;");
    } catch (Exception e) {
      LOG.error(e.getMessage(), e);
      ViewUtils.showError();
    }
  }

  void addOrderItem() {
    orderItem = new OrderItem();
    orderItem.setOrder(order);
    orderItemList.add(orderItem);
    order.setOrderItems(new HashSet<OrderItem>(orderItemList));
    orderWizardStep = 1;
  }

  public boolean isOrderEmpty() {
    return orderItemList.size() == 1;
  }

  public List<OrderDataAggregator> getAllOrderItems() {
    List<OrderDataAggregator> result = new ArrayList<OrderDataAggregator>(aggregatorMap.values().size());
    for (OrderDataAggregator aggregator : aggregatorMap.values()) {
      if (!aggregator.getCost().equals(BigDecimal.ZERO)) {
        result.add(aggregator);
      }
    }
    return result;
  }

  public OrderDataAggregator getAggregatorBySubService(Service service) {
    if (service == null) {
      ViewUtils.showError();
      return null;
    }
    if (ProductPartEnum.ROOT == ProductPartEnum.valueOf(service.getType())) {
      return aggregator;
    }
    return OrderDataAggregator.getAggregatorBySubService(aggregator, service);
  }

  private List<Service> getServicesForTabView() {
    if (servicesForTabView != null) {
      return servicesForTabView;
    }
    Service service = orderItem.getService();
    Set<Service> subServices = service.getSubServices();
    List<Service> resultList = new ArrayList<Service>(subServices.size() + 1);
    resultList.add(service);
    resultList.addAll(subServices);
    servicesForTabView = resultList;
    return resultList;
  }

  public Service getActiveSubService() {
    if (activeSubService == null) {
      activeSubService = getServicesForTabView().get(0);
    }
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
}