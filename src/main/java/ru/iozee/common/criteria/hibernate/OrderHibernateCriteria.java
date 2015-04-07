package ru.iozee.common.criteria.hibernate;

import org.hibernate.Criteria;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import ru.iozee.common.criteria.IOrderCriteria;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.OrderService;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public final class OrderHibernateCriteria extends CommonHibernateCriteria<Order> implements IOrderCriteria {

  public OrderHibernateCriteria(LazyViewService<Order> service) {
    super(service);
  }

  public OrderHibernateCriteria(OrderService service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(service, firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  @Override
  public void addOrderIdCondition(String orderId) {
    addContainsCondition("orderId", orderId);
  }

  @Override
  public void addClientCondition(Client client) {
    addCondition("client", client);
  }

  @Override
  public void addServicesCondition(final Collection<Service> services) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        DetachedCriteria detachedCriteria = DetachedCriteria.forClass(OrderItem.class, "orderItems");
        detachedCriteria.add(Restrictions.eqProperty("order.id", "OrderAlias.id"));
        detachedCriteria.add(Restrictions.in("service", services));
        criteria.add(Subqueries.exists(detachedCriteria.setProjection(Projections.property("orderItems.id"))));
      }
    });
  }

  @Override
  public void addDateBetweenCondition(Date startDate, Date endDate) {
    addBetweenCondition("dateCreated", startDate, endDate);
  }

  @Override
  public void addStartDateCondition(Date startDate) {
    addGreaterEqualCondition("dateCreated", startDate);
  }

  @Override
  public void addEndDateCondition(Date endDate) {
    addLessEqualCondition("dateCreated", endDate);
  }

  @Override
  public void addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {
    addBetweenCondition("cost", costFrom, costTo);
  }

  @Override
  public void addCostFromCondition(BigDecimal costFrom) {
    addGreaterEqualCondition("cost", costFrom);
  }

  @Override
  public void addCostToCondition(BigDecimal costTo) {
    addLessEqualCondition("cost", costTo);
  }

  @Override
  public void addStatusCondition(OrderStatus status) {
    addCondition("status", status);
  }

  @Override
  public void addNewStatusCondition() {
    addCondition("readiness", (byte) 0);
  }

  @Override
  public void addInWorkStatusCondition() {
    addBetweenCondition("readiness", (byte) 1, (byte) 99);
  }

  @Override
  public void addCompleteStatusCondition() {
    addCondition("readiness", (byte) 100);
  }
}