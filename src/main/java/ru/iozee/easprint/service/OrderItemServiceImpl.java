package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.utils.OrderUtils;
import ru.iozee.easprint.view.orders.Format;
import ru.iozee.easprint.view.orders.PrintWork;
import ru.iozee.easprint.view.orders.Side;
import ru.iozee.easprint.view.work.OrderDataAggregator;

import javax.transaction.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService {

  @Autowired
  private OrderItemDao orderItemDao;

  @Autowired
  private OrderService orderService;

  @Autowired
  private ServiceDao serviceDao;

  @Autowired
  private OrderFormatDao orderFormatDao;

  @Autowired
  private OrderMaterialDao orderMaterialDao;

  @Autowired
  private OrderPageCountDao orderPageCountDao;

  @Autowired
  private OrderPrintDao orderPrintDao;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  @Override
  public List<OrderItem> getAll() {
    return orderItemDao.getAll();
  }

  @Override
  public OrderItem create(OrderItem entity) {
    throw new UnsupportedOperationException();
  }

  @Override
  public OrderItem create(OrderItem orderItem, OrderDataAggregator orderDataAggregator) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.NEW));
    orderItem.setCost(orderDataAggregator.getCost());
    orderItem.setAmount(orderDataAggregator.getAmount());

    orderItemDao.create(orderItem);

    for (OrderDataAggregator aggregator : orderDataAggregator.getAllAggregators()) {
      /*
      ATTRIBUTES
       */
      createFormat(orderItem, aggregator);
      createMaterial(orderItem, aggregator);
      createPageCount(orderItem, aggregator);

      /*
      WORKS
       */
      createPrintWork(aggregator);
    }

    return orderItem;
  }

  private void createPrintWork(OrderDataAggregator aggregator) {
    PrintWork printWork = aggregator.getPrintWork();
    if (printWork != null) {
      if (printWork.getFacePrintType() != null) {
        createOrderPrint(aggregator, printWork, Side.FACE);  // FACE
        createOrderPrint(aggregator, printWork, Side.OTHER_SIDE); // OTHER SIDE
      }
    }
  }

  private void createPageCount(OrderItem orderItem, OrderDataAggregator aggregator) {
    Integer aggregatorPageCount = aggregator.getPageCount();
    if (aggregatorPageCount != null) {
      OrderPageCount pageCount = new OrderPageCount();
      pageCount.setOrderItem(orderItem);
      pageCount.setService(aggregator.getService());
      pageCount.setPageCount(aggregatorPageCount);
      orderPageCountDao.create(pageCount);
    }
  }

  private void createMaterial(OrderItem orderItem, OrderDataAggregator aggregator) {
    Material aggregatorMaterial = aggregator.getMaterial();
    if (aggregatorMaterial != null) {
      OrderMaterial orderMaterial = new OrderMaterial();
      orderMaterial.setOrderItem(orderItem);
      orderMaterial.setService(aggregator.getService());
      orderMaterial.setMaterial(aggregatorMaterial);
      orderMaterialDao.create(orderMaterial);
    }
  }

  private void createFormat(OrderItem orderItem, OrderDataAggregator aggregator) {
    Format aggregatorFormat = aggregator.getFormat();
    if (aggregatorFormat != null) {
      OrderFormat format = new OrderFormat();
      format.setOrderItem(orderItem);
      format.setService(aggregator.getService());
      format.setWidth(aggregatorFormat.getWidth());
      format.setHeight(aggregatorFormat.getHeight());
      orderFormatDao.create(format);
    }
  }

  private void createOrderPrint(OrderDataAggregator aggregator, PrintWork printWork, Side side) {
    OrderPrint orderPrint = new OrderPrint();
    orderPrint.setOrderItem(aggregator.getOrderItem());
    orderPrint.setService(aggregator.getService());
    PrintWork.PrintColor printType;
    switch (side) {
      case FACE:
        printType = printWork.getFacePrintType();
        break;
      case OTHER_SIDE:
        printWork.getBackPrintType();
      default:
        printType = printWork.getFacePrintType();
    }
    switch (printType) {
      case OFF:
        orderPrint.setNoPrint(true);
        break;
      case B_W:
        orderPrint.setBw(true);
        break;
      case FULL_COLOR:
        orderPrint.setFullColor(true);
        break;
      case CMYK:
        if (printWork.getFaceColors().contains("c")) {
          orderPrint.setC(true);
        }
        if (printWork.getFaceColors().contains("m")) {
          orderPrint.setM(true);
        }
        if (printWork.getFaceColors().contains("y")) {
          orderPrint.setY(true);
        }
        if (printWork.getFaceColors().contains("k")) {
          orderPrint.setK(true);
        }
        break;
    }
    orderPrint.setFaceSide(side == Side.FACE);
    orderPrintDao.create(orderPrint);
  }

  @Override
  public void update(OrderItem orderItem) {
   /* double dCost = orderItem.getService().getPrice() * orderItem.getAmount();
    BigDecimal cost = new BigDecimal(String.valueOf(dCost));
    orderItem.setCost(cost);
    orderItemDao.update(orderItem);
    updateOrderAfterOrderItemUpdate(orderItem.getOrder());*/
  }

  private void updateOrderAfterOrderItemUpdate(Order order) {
    OrderUtils.setOrderReadiness(order);
    OrderUtils.setOrderCost(order);
    orderService.update(order);
  }

  @Override
  public void delete(OrderItem orderItem) {
    orderItemDao.delete(orderItem);

    // TODO ?
    Order order = orderItem.getOrder();
    order.setItemCount(order.getItemCount() - 1);
    orderService.update(order);


    updateServiceCount(orderItem, -1);
    Set<OrderItem> orderItems = orderItem.getOrder().getOrderItems();
    if (orderItems == null) {
      orderItems = new HashSet<OrderItem>();
      orderItem.getOrder().setOrderItems(orderItems);
    }
    orderItems.remove(orderItem);
    updateOrderAfterOrderItemUpdate(orderItem.getOrder());
  }

  private void updateServiceCount(OrderItem orderItem, int delta) {
    /*ru.iozee.easprint.model.Service service = orderItem.getService();
    service.setOrderCount(service.getOrderCount() + delta);
    serviceDao.update(service);*/
  }

  public OrderItemStatus getStatusByCode(String code) {
    return orderItemStatusDao.getStatusByCode(code);
  }

  @Override
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  public OrderItemStatus getStatusByName(String name) {
    OrderItemStatus status = orderItemStatusDao.getByName(name);
    if (status == null) {
      throw new IllegalArgumentException("Error getting order item status by name: " + name);
    }
    return status;
  }

  @Override
  public void setStatus(String status, OrderItem orderItem) {
    if (Strings.isNullOrEmpty(status)) {
      throw new IllegalArgumentException("Error updating order item status: value provided is incorrect (" + status + ")");
    }
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(status));
    update(orderItem);
  }

  public OrderItemStatusDao getOrderItemStatusDao() {
    return orderItemStatusDao;
  }

  public void setOrderItemStatusDao(OrderItemStatusDao orderItemStatusDao) {
    this.orderItemStatusDao = orderItemStatusDao;
  }

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }
}
