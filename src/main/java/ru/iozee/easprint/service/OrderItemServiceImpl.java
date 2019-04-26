package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.security.RolesEnum;
import ru.iozee.common.security.SecurityUtils;
import ru.iozee.easprint.dao.OrderItemDao;
import ru.iozee.easprint.dao.OrderItemStatusDao;
import ru.iozee.easprint.enums.OrderItemStatusEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderItemStatus;
import ru.iozee.easprint.model.OrderItemStatusLink;
import ru.iozee.easprint.view.beans.TimelineEntry;

import java.io.Serializable;
import java.util.List;

/**
 * @author izerenev
 * Date: 05.06.2014
 */
@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService, Serializable {

    @Autowired
    private OrderItemDao orderItemDao;

    @Autowired
    private OrderItemStatusDao orderItemStatusDao;

    @Override
    public OrderItem createOrderItem(OrderItem orderItem) {
        orderItem.setStatus(orderItemStatusDao.getStatusByCode(OrderItemStatusEnum.NEW.toString()));
        orderItem = orderItemDao.save(orderItem);
        return orderItem;
    }

    /**
     * Called when the whole Order is deleted
     */
    @Override
    public void deleteWithoutOrderUpdate(OrderItem orderItem) {
        orderItemDao.delete(orderItem);
    }

    @Override
    public void update(OrderItem orderItem) {
        orderItemDao.save(orderItem);
    }

    @Override
    public boolean isStatusChangeAllowed(OrderItemStatusLink statusLink) {
        return SecurityUtils.isSA() || SecurityUtils.hasAnyRole(RolesEnum.toRoleSet(statusLink.getRoles()));
    }

    @Override
    public List<TimelineEntry> getTimelineEntriesByOrderItem(OrderItem orderItem) {
        return orderItemDao.getTimelineEntriesByOrderItem(orderItem);
    }

    @Override
    public List<TimelineEntry> getTimelineEntriesByOrder(Order order) {
        return orderItemDao.getTimelineEntriesByOrder(order);
    }

    @Override
    public void delete(OrderItem orderItem) {
        orderItemDao.delete(orderItem);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderItemStatus getItemStatusById(int id) {
        OrderItemStatus status = orderItemStatusDao.findOne(id);
        if (status == null) {
            throw new IllegalArgumentException("Error getting order item status by id: " + id);
        }
        return status;
    }

    @Override
    public void setStatus(OrderItemStatus status, OrderItem orderItem) {
        orderItem.setStatus(status);
        orderItemDao.save(orderItem);
    }
}
