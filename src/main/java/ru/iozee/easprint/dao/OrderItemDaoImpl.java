package ru.iozee.easprint.dao;

import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.query.AuditEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.iozee.easprint.dao.envers.EnversEntity;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.view.beans.TimelineEntry;

import javax.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Repository
public class OrderItemDaoImpl implements OrderItemDaoSpec {

  @Autowired
  private EntityManagerFactory entityManagerFactory;

  @Override
  public List<TimelineEntry> getTimelineEntriesByOrderItem(OrderItem orderItem) {
    List resultList = AuditReaderFactory.get(entityManagerFactory.createEntityManager())
        .createQuery()
        .forRevisionsOfEntity(OrderItem.class, false, false)
        .add(AuditEntity.property("status").hasChanged())
        .add(AuditEntity.id().eq(orderItem.getId()))
        .addOrder(AuditEntity.id().asc())
        .getResultList();
    if (resultList == null || resultList.isEmpty()) {
      return Collections.emptyList();
    }
    ArrayList<TimelineEntry> timelineEntries = new ArrayList<TimelineEntry>(resultList.size());
    for (Object result : resultList) {
      Object[] res = (Object[]) result;
      String title = ((OrderItem) res[0]).getStatus().getName();
      Date date = ((EnversEntity) res[1]).getRevisionDate();
      timelineEntries.add(new TimelineEntry(title, date));
    }
    return timelineEntries;
  }

  @Override
  public List<TimelineEntry> getTimelineEntriesByOrder(Order order) {
    List resultList = AuditReaderFactory.get(entityManagerFactory.createEntityManager())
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
      String title = ((OrderItem) res[0]).getStatus().getName();
      Date date = ((EnversEntity) res[1]).getRevisionDate();
      String group = ((OrderItem) res[0]).getService().getName();
      int groupId = ((OrderItem) res[0]).getId();
      timelineEntries.add(new TimelineEntry(title, date, group, groupId));
    }
    return timelineEntries;
  }

}
