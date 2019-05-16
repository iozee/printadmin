package ru.iozee.printadmin.dao;

import ru.iozee.printadmin.model.Order;
import ru.iozee.printadmin.model.OrderItem;
import ru.iozee.printadmin.view.beans.TimelineEntry;

import java.util.List;

public interface OrderItemDaoSpec {

    List<TimelineEntry> getTimelineEntriesByOrderItem(OrderItem orderItem);

    List<TimelineEntry> getTimelineEntriesByOrder(Order order);

}
