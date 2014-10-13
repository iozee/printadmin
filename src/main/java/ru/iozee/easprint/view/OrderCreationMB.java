package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.orders.OrderDataAggregator;

import javax.annotation.PostConstruct;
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

  private int orderWizardStep;

  private Order order;

  private OrderItem orderItem;

  private List<OrderItem> orderItemList = new ArrayList<OrderItem>();

  private OrderDataAggregator aggregator;

  // здесь хранится инфа по позициям заказа
  private Map<OrderItem, OrderDataAggregator> aggregatorMap;

  @PostConstruct
  public void reset() {
    order = new Order();
    orderItemList = new ArrayList<OrderItem>();
    addOrderItem();
    aggregatorMap = new HashMap<OrderItem, OrderDataAggregator>();
  }

  public OrderDataAggregator getAggregator() {
    return aggregator;
  }

  public Order getOrder() {
    return order;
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

  public Material getMaterialByName(String name) {
    return orderService.getMaterialByName(name);
  }

  public int getOrderWizardStep() {
    return orderWizardStep;
  }

  public void wizardStep2() {
    orderWizardStep = 1;
    if (orderItem.getService() == null) {
      ViewUtils.showError();
      LOG.error("Service is null");
      return;
    }
    aggregator = new OrderDataAggregator(orderItem);
    aggregatorMap.put(orderItem, aggregator);
  }

  public void wizardStep1() {
    orderWizardStep = 0;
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
    orderWizardStep = 0;
  }

  public boolean isOrderEmpty() {
    return orderItemList.size() == 1;
  }

  public OrderDataAggregator getAggregatorBySubService(Service service) {
    return OrderDataAggregator.getAggregatorBySubService(aggregator, service);
  }
}