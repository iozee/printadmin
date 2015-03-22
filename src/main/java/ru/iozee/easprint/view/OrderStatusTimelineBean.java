package ru.iozee.easprint.view;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineGroup;
import org.primefaces.extensions.model.timeline.TimelineModel;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.view.beans.TimelineEntry;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Named
@ViewScoped
public class OrderStatusTimelineBean implements Serializable {

  private Order order;

  private TimelineModel orderItemTimeline;

  private OrderItemService orderItemService;

  @PostConstruct
  public void init() {
    orderItemService = MyBeansFactory.getInstance().getOrderItemService();
  }

  public TimelineModel getOrderItemTimeline() {
    return orderItemTimeline;
  }

  public void setOrderItemTimeline(TimelineModel orderItemTimeline) {
    this.orderItemTimeline = orderItemTimeline;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
    initTimeline();
  }

  private void initTimeline() {
    if (order == null) {
      return;
    }
    orderItemTimeline = new TimelineModel();
    List<TimelineEntry> timelineEntries = orderItemService.getTimelineEntriesByOrder(order);

    Table<Integer, Date, String> table = HashBasedTable.create();

    for (TimelineEntry entry : timelineEntries) {
      table.put(entry.getGroupId(), entry.getDate(), entry.getTitle());
    }

    Map<Integer, Map<Date, String>> rowMap = table.rowMap();
    for (Map.Entry<Integer, Map<Date, String>> entry : rowMap.entrySet()) {
      TimelineGroup group = new TimelineGroup(entry.getKey(), entry.getKey());
      orderItemTimeline.addGroup(group);
      for (Map.Entry<Date, String> eventEntry : entry.getValue().entrySet()) {
        TimelineEvent event = new TimelineEvent(eventEntry.getValue(), eventEntry.getKey());
        event.setGroup(groupId);
        orderItemTimeline.add(event);
      }
    }
  }

}
