package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import lombok.*;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class OrderCriteria implements ICriteria {

  private String orderId;

  private Date startDate;

  private Date endDate;

  private BigDecimal costFrom;

  private BigDecimal costTo;

  private Client client;

  private OrderStatusEnum status;

  private List<Service> services;

  /**
   * Reset search criteria
   */
  public void clear() {
    orderId = null;
    client = null;
    startDate = null;
    endDate = null;
    costFrom = null;
    costTo = null;
    status = null;
    services = null;
  }

  @Override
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
