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
import ru.iozee.easprint.service.OrderSearchBean;
import ru.iozee.easprint.service.OrderService;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@Deprecated
public final class OrderHibernateCriteria extends CommonHibernateCriteria<Order> implements IOrderCriteria {

  public OrderHibernateCriteria(LazyViewService<Order> service) {
    super(service);
  }

  public OrderHibernateCriteria(OrderService service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(service, firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  @Override
  public List<Order> getAllByCriteria(OrderSearchBean searchBean) {
    return getAll();
  }

  @Override
  public int getCountByCriteria(OrderSearchBean searchBean) {
    return getCount();
  }

    public IOrderCriteria addOrderIdCondition(String orderId) {
    addContainsCondition("orderId", orderId);
    return this;
  }

  public IOrderCriteria addClientCondition(Client client) {
    addCondition("client", client);
    return this;
  }

  public IOrderCriteria addServicesCondition(final Collection<Service> services) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        DetachedCriteria detachedCriteria = DetachedCriteria.forClass(OrderItem.class, "orderItems");
        detachedCriteria.add(Restrictions.eqProperty("order.id", "OrderAlias.id"));
        detachedCriteria.add(Restrictions.in("service", services));
        criteria.add(Subqueries.exists(detachedCriteria.setProjection(Projections.property("orderItems.id"))));
      }
    });
    return this;
  }

  public IOrderCriteria addDateBetweenCondition(Date startDate, Date endDate) {
    addBetweenCondition("dateCreated", startDate, endDate);
    return this;
  }

  public IOrderCriteria addStartDateCondition(Date startDate) {
    addGreaterEqualCondition("dateCreated", startDate);
    return this;
  }

  public IOrderCriteria addEndDateCondition(Date endDate) {
    addLessEqualCondition("dateCreated", endDate);
    return this;
  }

  public IOrderCriteria addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {
    addBetweenCondition("cost", costFrom, costTo);
    return this;
  }

  public IOrderCriteria addCostFromCondition(BigDecimal costFrom) {
    addGreaterEqualCondition("cost", costFrom);
    return this;
  }

  public IOrderCriteria addCostToCondition(BigDecimal costTo) {
    addLessEqualCondition("cost", costTo);
    return this;
  }

  public IOrderCriteria addNewStatusCondition() {
    addCondition("readiness", (byte) 0);
    return this;
  }

  public IOrderCriteria addInWorkStatusCondition() {
    addBetweenCondition("readiness", (byte) 1, (byte) 99);
    return this;
  }

  public IOrderCriteria addCompleteStatusCondition() {
    addCondition("readiness", (byte) 100);
    return this;
  }
}