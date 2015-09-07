package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class OrderCriteria implements ICriteria {

  private String orderId;

  private Date startDate;

  private Date endDate;

  private BigDecimal costFrom;

  private BigDecimal costTo;

  private Client client;

  private OrderStatusEnum status;

  private List<Service> services;

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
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

  public BigDecimal getCostFrom() {
    return costFrom;
  }

  public void setCostFrom(BigDecimal costFrom) {
    this.costFrom = costFrom;
  }

  public BigDecimal getCostTo() {
    return costTo;
  }

  public void setCostTo(BigDecimal costTo) {
    this.costTo = costTo;
  }

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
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

  /**
   * Reset search criteria
   */
  public void reset() {
    orderId = null;
    client = null;
    startDate = null;
    endDate = null;
    costFrom = null;
    costTo = null;
    status = null;
    services = null;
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
