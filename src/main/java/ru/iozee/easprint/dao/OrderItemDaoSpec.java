package ru.iozee.easprint.dao;

import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.view.beans.TimelineEntry;

import java.util.List;

public interface OrderItemDaoSpec {

    List<TimelineEntry> getTimelineEntriesByOrderItem(OrderItem orderItem);

    List<TimelineEntry> getTimelineEntriesByOrder(Order order);

}
