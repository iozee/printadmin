package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.enums.ProductPartEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.*;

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

  private List<OrderItem> orderItemList = new ArrayList<OrderItem>();

  private OrderDataAggregator aggregator;

  // здесь хранится инфа по позициям заказа
  private Map<OrderItem, OrderDataAggregator> aggregatorMap;

  public void resetForNewOrder() {
    init(true);
  }

  public void resetForAddingItems() {
    init(false);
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

  /**
   * transition to step 2 from step 1
   */
  public void wizardStep21() {
    orderWizardStep = 2;
    if (orderItem.getService() == null) {
      ViewUtils.showError();
      LOG.error("Service is null");
      return;
    }
    aggregator = new OrderDataAggregator(orderItem);
    aggregatorMap.put(orderItem, aggregator);
    // need to re-init subservices tabs when adding item
    initServicesForTabView();
  }

  /**
   * transition to step 3
   */
  public void wizardStep3() {
    orderWizardStep = 3;
  }

  public void cancelItemAddition() {
    aggregatorMap.remove(orderItem);
    wizardStep3();
  }

  /**
   * transition to step 2
   */
  public void wizardStep2() {
    orderWizardStep = 2;
    activeSubService = getServicesForTabView().get(0);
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

  public void addOrderItem() {
    orderItem = new OrderItem();
    orderItem.setOrder(order);
    orderItemList.add(orderItem);
    order.setOrderItems(new HashSet<OrderItem>(orderItemList));
    orderWizardStep = 1;
  }

  public boolean isOrderEmpty() {
    return orderItemList.size() == 1;
  }

  public Collection<OrderDataAggregator> getAllOrderItems() {
    return aggregatorMap.values();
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

  public List<Service> getServicesForTabView() {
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
    Service service = orderItem.getService();
    Set<Service> subServices = service.getSubServices();
    List<Service> resultList = new ArrayList<Service>(subServices.size() + 1);
    resultList.add(service);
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
    aggregatorMap.remove(aggregatorToDelete.getOrderItem());
    ViewUtils.showMessage("Позиция удалена из заказа");
  }
}