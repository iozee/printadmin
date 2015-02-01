package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 21.10.2014
 */
public enum OrderItemStatusEnum {

  NEW("Новый"),

  COMPLETE("Выполнен");

  private final String name;

  OrderItemStatusEnum(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

}
