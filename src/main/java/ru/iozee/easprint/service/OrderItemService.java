package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.model.OrderItemStatusLink;
import ru.iozee.easprint.view.beans.TimelineEntry;

import java.util.List;

/**
 * @author izerenev
 * Date: 02.06.2014
 */
@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface OrderItemService {

    OrderItemStatus getItemStatusById(int id);

    @PreAuthorize(SPELSecurityExpressions.MANAGER)
    void setStatus(OrderItemStatus status, OrderItem orderItem);

    @PreAuthorize(SPELSecurityExpressions.MANAGER)
    OrderItem createOrderItem(OrderItem orderItem);

    @PreAuthorize(SPELSecurityExpressions.MANAGER)
    void delete(OrderItem orderItem);

    @PreAuthorize(SPELSecurityExpressions.MANAGER)
    void deleteWithoutOrderUpdate(OrderItem orderItem);

    @PreAuthorize(SPELSecurityExpressions.MANAGER)
    void update(OrderItem orderItem);

    boolean isStatusChangeAllowed(OrderItemStatusLink statusLink);

    List<TimelineEntry> getTimelineEntriesByOrderItem(OrderItem orderItem);

    List<TimelineEntry> getTimelineEntriesByOrder(Order order);

}
