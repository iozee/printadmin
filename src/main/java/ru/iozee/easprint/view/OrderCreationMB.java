package ru.iozee.easprint.view;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.work.OrderDataAggregator;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.math.BigDecimal;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderCreationMB {

  @Resource
  private OrderService orderService;

  @Qualifier("orderItemServiceImpl")
  @Resource
  private OrderItemService orderItemService;

  private Order order;

  private OrderItem orderItem;

  private OrderDataAggregator aggregator;

  private Service service;

  private BigDecimal orderCost = BigDecimal.ZERO;

  public void reset() {
    if (service != null) {
      aggregator = new OrderDataAggregator(service, orderService);
    }
    order = new Order();
    orderItem = new OrderItem();
    orderItem.setOrder(order);
  }

  public void setService(Service service) {
    this.service = service;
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

  public void updateOrderCost() {
    orderCost = getOnePiecePrice().multiply(BigDecimal.valueOf(orderItem.getAmount()));
  }

  private BigDecimal getOnePiecePrice() {
    return BigDecimal.ZERO;
  }
}