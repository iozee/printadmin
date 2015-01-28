package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.common.service.CrudService;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface OrderItemService extends CrudService<OrderItem> {

  List<OrderItemStatus> getAllStatuses();

  OrderItemStatus getItemStatusById(int id);

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void setStatus(OrderItemStatusEnum status, OrderItem orderItem);

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void create(OrderDataAggregator orderDataAggregator) throws Exception;

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void update(OrderDataAggregator orderDataAggregator) throws Exception;

}
