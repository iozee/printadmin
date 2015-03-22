package ru.iozee.easprint.view;

import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.view.beans.TimelineEntry;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class OrderItemStatusTimelineBean implements Serializable {

  private OrderItem orderItem;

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

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
    initTimeline();
  }

  private void initTimeline() {
    if (orderItem == null) {
      return;
    }
    orderItemTimeline = new TimelineModel();
    List<TimelineEntry> timelineEntries = orderItemService.getTimelineEntries();
    for (TimelineEntry entry : timelineEntries) {
      orderItemTimeline.add(new TimelineEvent(entry.getTitle(), entry.getDate()));
    }
  }

}
