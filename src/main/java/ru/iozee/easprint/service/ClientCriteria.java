package ru.iozee.easprint.service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientCriteria implements ICriteria {

  private String name;

  private String mobileFirst;

  private String phoneFirst;

  private String email;

  private Integer ordersCountFrom;

  private Integer ordersCountTo;

  public void clear() {
    name = null;
    mobileFirst = null;
    phoneFirst = null;
    email = null;
    ordersCountFrom = null;
    ordersCountTo = null;
  }

  @Override
  public boolean isSearchOn() {
    return false;
  }

}
