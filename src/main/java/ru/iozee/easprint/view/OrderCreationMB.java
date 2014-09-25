package ru.iozee.easprint.view;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderFormat;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.math.BigDecimal;
import java.util.List;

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

  private List<OrderItem> orderItemList;

  private OrderFormat format;

  private List<OrderFormat> formatList;

  private BigDecimal cost = BigDecimal.ZERO;

  public Order getOrder() {
    return order;
  }

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public List<OrderItem> getOrderItemList() {
    return orderItemList;
  }

  public OrderFormat getFormat() {
    return format;
  }

  public List<OrderFormat> getFormatList() {
    return formatList;
  }

  public void updateOrderCost() {
    cost = getOnePiecePrice().multiply(BigDecimal.valueOf(orderItem.getAmount()));
  }

  private BigDecimal getOnePiecePrice() {
    BigDecimal result = BigDecimal.ZERO;
    return result;
  }
}