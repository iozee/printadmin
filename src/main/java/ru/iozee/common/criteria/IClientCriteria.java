package ru.iozee.common.criteria;

public interface IClientCriteria {
  void addNameCondition(String name);

  void addMobileFirstCondition(String mobileFirst);

  void addPhoneFirstCondition(String phoneFirst);

  void addEmailCondition(String email);

  void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo);

  void addOrdersCountFromCondition(Integer ordersCountFrom);

  void addOrdersCountToCondition(Integer ordersCountTo);
}
