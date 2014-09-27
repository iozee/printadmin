package ru.iozee.easprint.view.work;

import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.orders.Format;
import ru.iozee.easprint.view.orders.PrintWork;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Здесь собираем данные по заказу.
 * Почему не замапить на сущности сразу - у услуг (и подуслуг) есть разные виды работ.
 * Пришлось бы ввести transient-поля в класс услуги для каждого вида работ и потом всё равно отдельно создавать записи
 * для работ. Потому никакого нормального маппинга не получится.
 *
 * @author izerenev
 *         Date: 17.09.2014
 */
public class OrderDataAggregator {

  private OrderService orderService;

  private BigDecimal cost = BigDecimal.ZERO;

  private OrderDataAggregator() {
  }

  public OrderDataAggregator(Service service, OrderService orderService) {
    this.service = service;
    this.orderService = orderService;
    Set<Service> subServicesSet = service.getSubServices();
    subServiceOrderData = new HashMap<Service, OrderDataAggregator>(subServicesSet.size());
    for (Service subService : subServicesSet) {
      OrderDataAggregator orderDataAggregator = new OrderDataAggregator();
      subServiceOrderData.put(subService, orderDataAggregator);
    }
  }

  private Service service;

  private Map<Service, OrderDataAggregator> subServiceOrderData;

  private int amount = 50;

  // work types
  private PrintWork printWork = new PrintWork();

  // attributes
  private Format format = new Format();

  private Material material = new Material();

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public PrintWork getPrintWork() {
    return printWork;
  }

  public Format getFormat() {
    return format;
  }

  public Material getMaterial() {
    return material;
  }

  public void setMaterial(Material material) {
    this.material = material;
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public Map<Service, OrderDataAggregator> getSubServiceOrderData() {
    return subServiceOrderData;
  }

  public void setSubServiceOrderData(Map<Service, OrderDataAggregator> subServiceOrderData) {
    this.subServiceOrderData = subServiceOrderData;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public void countOrderCost() {
    cost = getOnePiecePrice().multiply(BigDecimal.valueOf(amount));
  }

  private BigDecimal getOnePiecePrice() {
    BigDecimal result = BigDecimal.ZERO;
    if (material != null) {
      result = result.add(BigDecimal.valueOf(material.getPrice()));
    }
    for (OrderDataAggregator dataAggregator : subServiceOrderData.values()) {
      if (dataAggregator.getMaterial() != null) {
        result = result.add(BigDecimal.valueOf(dataAggregator.getMaterial().getPrice()));
      }
    }
    return result;
  }
}
