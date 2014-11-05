package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.enums.ProductPartEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.math.BigDecimal;
import java.util.*;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderCreationMB {

  private static final Logger LOG = LoggerFactory.getLogger(OrderCreationMB.class);

  @Resource
  private OrderService orderService;

  @Qualifier("orderItemServiceImpl")
  @Resource
  private OrderItemService orderItemService;

  private int orderWizardStep = 1;

  private Order order;

  private OrderItem orderItem;

  private List<OrderItem> orderItemList = new ArrayList<OrderItem>();

  private OrderDataAggregator aggregator;

  // здесь хранится инфа по позициям заказа
  private Map<OrderItem, OrderDataAggregator> aggregatorMap;

  //@PostConstruct
  public void resetForNewOrder() {
    init(true);
  }

  public void resetForAddingItems() {
    init(false);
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

  private BigDecimal getOnePiecePrice() {
    return BigDecimal.ZERO;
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

  public void wizardStep1() {
    orderWizardStep = 1;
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

  public List<Service> getServicesForTabView() {
    Service service = orderItem.getService();
    Set<Service> subServices = service.getSubServices();
    List<Service> resultList = new ArrayList<Service>(subServices.size() + 1);
    resultList.add(service);
    resultList.addAll(subServices);
    return resultList;
  }
}