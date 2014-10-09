package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.service.utils.OrderUtils;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.creators.OrderItemCreator;
import ru.iozee.easprint.view.orders.enums.IService;
import ru.iozee.easprint.view.orders.enums.ServiceEnum;
import ru.iozee.easprint.view.orders.enums.ServiceWorkEnum;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@Service
@Transactional(propagation = Propagation.MANDATORY)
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
  private OrderPrintDao orderPrintDao;

  @Autowired
  private OrderNotebookDao orderNotebookDao;

  @Autowired
  private OrderItemStatusDao orderItemStatusDao;

  private Map<IService, CommonDao> daoMap;

  @PostConstruct
  public void initDaoMap() {
    daoMap = new HashMap<IService, CommonDao>();
    daoMap.put(ServiceEnum.NOTEBOOK, orderNotebookDao);
    daoMap.put(ServiceWorkEnum.PRINT, orderPrintDao);
  }

  @Override
  public List<OrderItem> getAll() {
    return orderItemDao.getAll();
  }

  @Override
  public OrderItem create(OrderItem entity) {
    throw new UnsupportedOperationException();
  }

  @Override
  public OrderItem create(OrderItem orderItem, OrderDataAggregator aggregator) {
    orderItem.setStatus(orderItemStatusDao.getStatusByCode(EAPrintConsts.OrderItemStatusCode.NEW));
    orderItem.setCost(aggregator.getCost());
    orderItem.setAmount(aggregator.getAmount());
    orderItemDao.create(orderItem);
    new OrderItemCreator(aggregator).create();
    return orderItem;
  }

  @Override
  public void update(OrderItem orderItem) {
    throw new UnsupportedOperationException();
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
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public OrderItemStatus getStatusByCode(String code) {
    return orderItemStatusDao.getStatusByCode(code);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<OrderItemStatus> getAllStatuses() {
    return orderItemStatusDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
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
}
