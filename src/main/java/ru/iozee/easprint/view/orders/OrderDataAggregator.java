package ru.iozee.easprint.view.orders;

import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.enums.ProductPartEnum;

import java.math.BigDecimal;
import java.util.*;

/**
 * Здесь собираем данные по позиции заказа.
 * <p/>
 * Почему не замапить на сущности сразу - у услуг (и подуслуг) есть разные виды работ.
 * Пришлось бы ввести transient-поля в класс услуги для каждого вида работ и потом всё равно отдельно создавать записи
 * для работ. Потому никакого нормального маппинга не получится.
 *
 * @author izerenev
 *         Date: 17.09.2014
 */
public class OrderDataAggregator {

  public OrderDataAggregator(OrderItem orderItem) {
    this(orderItem.getService(), orderItem);
  }

  private OrderDataAggregator(Service service, OrderItem orderItem) {
    this.orderItem = orderItem;
    this.service = service;
    Set<Service> subServicesSet = service.getSubServices();
    subServiceOrderData = new HashMap<ProductPartEnum, OrderDataAggregator>(subServicesSet.size());
    for (Service subService : subServicesSet) {
      OrderDataAggregator orderDataAggregator = new OrderDataAggregator(subService, orderItem);
      subServiceOrderData.put(ProductPartEnum.getByValue(subService.getType()), orderDataAggregator);
    }
    initAttributesAndWorks();
  }

  private OrderItem orderItem;

  private Map<ProductPartEnum, OrderDataAggregator> subServiceOrderData;

  private BigDecimal cost = BigDecimal.ZERO;

  private int amount = 50;

  private Service service;

  // work types
  private PrintWork facePrintWork;

  private PrintWork backPrintWork;

  private Lamination lamination;

  // attributes
  private Format format = new Format();

  private Material material;

  private Integer pageCount;

  public int getAmount() {
    return amount;
  }

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public Integer getPageCount() {
    return pageCount;
  }

  public void setPageCount(Integer pageCount) {
    this.pageCount = pageCount;
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public PrintWork getFacePrintWork() {
    return facePrintWork;
  }

  public PrintWork getBackPrintWork() {
    return backPrintWork;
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

  public Map<ProductPartEnum, OrderDataAggregator> getSubServiceOrderData() {
    return subServiceOrderData;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public Lamination getLamination() {
    return lamination;
  }

  public void setLamination(Lamination lamination) {
    this.lamination = lamination;
  }

  public void setCost(BigDecimal cost) {
    this.cost = cost;
  }

  // business logic

  /**
   * Инициализируем атрибуты и работы, если для данной услуги они определены
   */
  private void initAttributesAndWorks() {
    facePrintWork = new PrintWork(service);
    backPrintWork = new PrintWork(service);
  }

  public void updateOrderItemCost() {
    cost = getOnePiecePrice().multiply(BigDecimal.valueOf(amount));
  }

  private BigDecimal getOnePiecePrice() {
    BigDecimal result = BigDecimal.ZERO;
    if (material != null) {
      result = result.add(material.getPrice());
    }
    for (OrderDataAggregator dataAggregator : subServiceOrderData.values()) {
      if (dataAggregator.getMaterial() != null) {
        result = result.add(dataAggregator.getMaterial().getPrice());
      }
    }
    return result;
  }

  /**
   * обложка
   *
   * @return
   */
  public OrderDataAggregator getCover() {
    return subServiceOrderData.get(ProductPartEnum.COVER);
  }

  /**
   * блок
   *
   * @return
   */
  public OrderDataAggregator getBlock() {
    return subServiceOrderData.get(ProductPartEnum.BLOCK);
  }

  /**
   * подложка
   *
   * @return
   */
  public OrderDataAggregator getCoverBack() {
    return subServiceOrderData.get(ProductPartEnum.COVER_BACK);
  }

  public static OrderDataAggregator getAggregatorBySubService(OrderDataAggregator rootAggregator, Service service) {
    if (service == null) {
      ViewUtils.showError();
      throw new IllegalArgumentException();
    }
    OrderDataAggregator aggregatorByService = rootAggregator.getSubServiceOrderData().get(ProductPartEnum.getByValue(service.getType()));
    if (aggregatorByService == null) {
      ViewUtils.showError();
      throw new IllegalStateException();
    }
    return aggregatorByService;
  }
}
