package ru.iozee.easprint.service.orders.utils;

import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.model.orders.*;

/**
 * @author izerenev
 *         Date: 26.01.2015
 */
public final class OrderItemFactory {

  private OrderItemFactory() {
  }

  public static OrderItem createOrderItemByService(Order order, Service service) {
    String serviceCode = service.getCode();
    OrderItem result = null;
    if (serviceCode.equals(ServiceEnum.NOTEBOOK.name())) {
      result = new OrderNotebook();
    }
    if (serviceCode.equals(ServiceEnum.BANNER.name())) {
      result = new OrderBanner();
    }
    if (serviceCode.equals(ServiceEnum.VISITING_CARD.name())) {
      result = new OrderVisitingCard();
    }
    if (serviceCode.equals(ServiceEnum.BROCHURE.name())) {
      result = new OrderBrochure();
    }
    if (serviceCode.equals(ServiceEnum.LEAFLET.name())) {
      result = new OrderLeaflet();
    }
    if (result == null) {
      throw new IllegalArgumentException();
    }
    result.setService(service);
    result.setOrder(order);
    return result;
  }

}
