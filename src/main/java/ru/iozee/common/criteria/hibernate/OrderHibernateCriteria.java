package ru.iozee.common.criteria.hibernate;

import org.hibernate.Criteria;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderStatus;
import ru.iozee.easprint.model.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public final class OrderHibernateCriteria extends CommonHibernateCriteria {

  public OrderHibernateCriteria() {
    super();
  }

  public OrderHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  public void addOrderIdCondition(String orderId) {
    addContainsCondition("orderId", orderId);
  }

  public void addClientCondition(Client client) {
    addCondition("client", client);
  }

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

  public void addDateBetweenCondition(Date startDate, Date endDate) {
    addBetweenCondition("dateCreated", startDate, endDate);
  }

  public void addStartDateCondition(Date startDate) {
    addGreaterEqualCondition("dateCreated", startDate);
  }

  public void addEndDateCondition(Date endDate) {
    addLessEqualCondition("dateCreated", endDate);
  }

  public void addCostBetweenCondition(BigDecimal costFrom, BigDecimal costTo) {
    addBetweenCondition("cost", costFrom, costTo);
  }

  public void addCostFromCondition(BigDecimal costFrom) {
    addGreaterEqualCondition("cost", costFrom);
  }

  public void addCostToCondition(BigDecimal costTo) {
    addLessEqualCondition("cost", costTo);
  }

  public void addStatusCondition(OrderStatus status) {
    addCondition("status", status);
  }

  public void addNewStatusCondition() {
    addCondition("readiness", (byte) 0);
  }

  public void addInWorkStatusCondition() {
    addBetweenCondition("readiness", (byte) 1, (byte) 99);
  }

  public void addCompleteStatusCondition() {
    addCondition("readiness", (byte) 100);
  }
}