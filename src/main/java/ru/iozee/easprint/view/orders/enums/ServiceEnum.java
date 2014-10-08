package ru.iozee.easprint.view.orders.enums;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public enum ServiceEnum implements IService {

  NOTEBOOK;

  public static ServiceEnum getByValue(String value) {
    for (ServiceEnum type : ServiceEnum.values()) {
      if (type.name().equalsIgnoreCase(value)) {
        return type;
      }
    }
    return null;
  }
}
