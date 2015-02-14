package ru.iozee.easprint.service.orders.utils;

import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.orders.builders.EntityBuilder;
import ru.iozee.easprint.service.orders.builders.NotebookBuilder;
import ru.iozee.easprint.service.orders.builders.VisitingCardBuilder;

/**
 * @author izerenev
 *         Date: 26.01.2015
 */
public final class OrderItemBuilderFactory {

  private OrderItemBuilderFactory() {
  }

  private static EntityBuilder getBuilder(Service service) {
    String serviceCode = service.getCode();
    if (serviceCode.equals(ServiceEnum.NOTEBOOK.name())) {
      return new NotebookBuilder();
    }
    if (serviceCode.equals(ServiceEnum.BANNER.name())) {

    }
    if (serviceCode.equals(ServiceEnum.VISITING_CARD.name())) {
      return new VisitingCardBuilder();
    }
    if (serviceCode.equals(ServiceEnum.BROCHURE.name())) {

    }
    if (serviceCode.equals(ServiceEnum.LEAFLET.name())) {

    }
    throw new IllegalArgumentException();
  }

  public static OrderItem createOrderItemByService(Order order, Service service) {
    OrderItem result = getBuilder(service).build();
    result.setService(service);
    result.setOrder(order);
    return result;
  }

}
