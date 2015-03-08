package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.criteria.OrderCriteria;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.PFSortOrderConverter;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderService;

import javax.faces.bean.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 20.11.2014
 */
@Named
@ViewScoped
public class OrderSearchMB implements Serializable {

    @Inject
    private OrderService orderService;

    private LazyDataModel<Order> lazyDataModel;

    private String orderId;

    private Date startDate;

    private Date endDate;

    private BigDecimal costFrom;

    private BigDecimal costTo;

    private Client client;

    private OrderStatusEnum status;

    private List<Service> services;

    public OrderService getOrderService() {
        return orderService;
    }

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getCostTo() {
        return costTo;
    }

    public void setCostTo(BigDecimal costTo) {
        this.costTo = costTo;
    }

    public BigDecimal getCostFrom() {
        return costFrom;
    }

    public void setCostFrom(BigDecimal costFrom) {
        this.costFrom = costFrom;
    }

    public OrderStatusEnum getStatus() {
        return status;
    }

    public void setStatus(OrderStatusEnum status) {
        this.status = status;
    }

    public List<Service> getServices() {
        return services;
    }

    public void setServices(List<Service> services) {
        this.services = services;
    }

    public LazyDataModel<Order> getLazyDataModel() {
        if (lazyDataModel == null) {
            initDataModel();
        }
        return lazyDataModel;
    }

    private void initDataModel() {
        lazyDataModel = new LazyDataModel<Order>() {
            @Override
            public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {

                OrderCriteria myCriteria = getOrderCriteria(first, pageSize, sortField, sortOrder, filters);

                List<Order> result = orderService.getAllByCriteria(myCriteria);
                lazyDataModel.setRowCount(orderService.getObjectsCount(myCriteria));
                return result;
            }
        };
    }

    private OrderCriteria getOrderCriteria(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        OrderStatusEnum statusFilter = null;
        if (filters.containsKey("status")) {
            statusFilter = (OrderStatusEnum) filters.remove("status");
        }
        OrderCriteria myCriteria = new OrderCriteria(first, pageSize, sortField, PFSortOrderConverter.getMySortOrder(sortOrder), filters);
        if (statusFilter != null) {
            addStatusCondition(statusFilter, myCriteria);
        }
        return myCriteria;
    }

    public void search() {
        if (!isSearchOn()) {
            return;
        }
        lazyDataModel = new LazyDataModel<Order>() {
            @Override
            public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {

                OrderCriteria criteria = getOrderCriteria(first, pageSize, sortField, sortOrder, filters);

                if (!Strings.isNullOrEmpty(orderId)) {
                    criteria.addOrderIdCondition(orderId);
                }

                if (client != null) {
                    criteria.addClientCondition(client);
                }

                if (startDate != null && endDate != null) {
                    criteria.addDateBetweenCondition(startDate, endDate);
                } else if (startDate != null) {
                    criteria.addStartDateCondition(startDate);
                } else if (endDate != null) {
                    criteria.addEndDateCondition(endDate);
                }

                if (costFrom != null && costTo != null) {
                    criteria.addCostBetweenCondition(costFrom, costTo);
                } else if (costFrom != null) {
                    criteria.addCostFromCondition(costFrom);
                } else if (costTo != null) {
                    criteria.addCostToCondition(costTo);
                }

                if (status != null) {
                    addStatusCondition(status, criteria);
                }

                if (services != null && !services.isEmpty()) {
                    criteria.addServicesCondition(services);
                }

                List<Order> result = orderService.getAllByCriteria(criteria);
                lazyDataModel.setRowCount(orderService.getObjectsCount(criteria));
                return result;
            }
        };
    }

    private void addStatusCondition(OrderStatusEnum statusFilter, OrderCriteria criteria) {
        switch (statusFilter) {
            case NEW:
                criteria.addNewStatusCondition();
                break;
            case IN_WORK:
                criteria.addInWorkStatusCondition();
                break;
            case COMPLETE:
                criteria.addCompleteStatusCondition();
                break;
        }
    }

    /**
     * Reset search criteria
     */
    public void resetSearch() {
        if (isSearchOn()) {
            initDataModel();
            orderId = null;
            client = null;
            startDate = null;
            endDate = null;
            costFrom = null;
            costTo = null;
            status = null;
            services = null;
        }
    }

    public boolean isSearchOn() {
        return !Strings.isNullOrEmpty(orderId) ||
                client != null ||
                startDate != null ||
                endDate != null ||
                costFrom != null ||
                costTo != null ||
                status != null ||
                (services != null && !services.isEmpty());
    }

    public String convertDate(Date date) {
        return new SimpleDateFormat("dd.MM.yyyy").format(date);
    }

    public boolean containsService(ServiceEnum serviceEnum) {
        if (services == null) {
            return false;
        }
        for (Service service : services) {
            if (service.getCode().equals(serviceEnum.toString())) {
                return true;
            }
        }
        return false;
    }

    public void removeService(ServiceEnum serviceEnum) {
        if (services == null) {
            return;
        }
        for (Iterator<Service> iterator = services.iterator(); iterator.hasNext(); ) {
            if (iterator.next().getCode().equals(serviceEnum.toString())) {
                iterator.remove();
                return;
            }
        }
    }
}
