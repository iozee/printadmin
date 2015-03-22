package ru.iozee.easprint.dao;

import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.query.AuditEntity;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.dao.envers.EnversEntity;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.view.beans.TimelineEntry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@Repository
public class OrderItemDao extends CommonDaoImpl<OrderItem> {

  public List<TimelineEntry> getTimelineEntries() {
    List resultList = AuditReaderFactory.get(getSession())
        .createQuery()
        .forRevisionsOfEntity(OrderItem.class, false, false)
        .add(AuditEntity.property("status").hasChanged())
        .addOrder(AuditEntity.id().asc())
        .getResultList();
    if (resultList == null || resultList.isEmpty()) {
      return Collections.emptyList();
    }
    ArrayList<TimelineEntry> timelineEntries = new ArrayList<TimelineEntry>(resultList.size());
    for (Object result : resultList) {
      Object[] res = (Object[]) result;
      timelineEntries.add(new TimelineEntry(((OrderItem) res[0]).getStatus().getName(), ((EnversEntity) res[1]).getRevisionDate()));
    }
    return timelineEntries;
  }

  public List<TimelineEntry> getTimelineEntriesByOrder(Order order) {
    List resultList = AuditReaderFactory.get(getSession())
        .createQuery()
        .forRevisionsOfEntity(OrderItem.class, false, false)
        .add(AuditEntity.property("order").eq(order))
        .add(AuditEntity.property("status").hasChanged())
        .addOrder(AuditEntity.id().asc())
        .getResultList();
    if (resultList == null || resultList.isEmpty()) {
      return Collections.emptyList();
    }
    ArrayList<TimelineEntry> timelineEntries = new ArrayList<TimelineEntry>(resultList.size());
    for (Object result : resultList) {
      Object[] res = (Object[]) result;
      timelineEntries.add(new TimelineEntry(((OrderItem) res[0]).getStatus().getName(), ((EnversEntity) res[1]).getRevisionDate(), ((OrderItem) res[0]).getService().getName(), ((EnversEntity) res[1]).getId()));
    }
    return timelineEntries;
  }

}
