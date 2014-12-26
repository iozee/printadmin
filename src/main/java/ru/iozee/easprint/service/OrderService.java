package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;

import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface OrderService extends CrudService<Order>, LazyViewService<Order> {

  List<Order> getOrdersByClient(Client client);

  OrderStatus getStatusById(int id);

  OrderStatus getStatusByCode(String code);

  List<OrderStatus> getAllStatuses();

  Order getFirstOrder();

  int getOrdersCountByStatus(OrderStatusEnum status);

  String getNewOrderId();

  List<Material> getAllMaterials();

  <Entity extends CommonEntity> Entity getEntityById(int id, Class<Entity> cls);

  int getAllCount();

  List<Lamination> getAllLaminations();

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void create(Order order, Map<OrderItem, OrderDataAggregator> aggregator) throws Exception;

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  Order create(Order entity);

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void update(Order entity);

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void delete(Order entity);
}
