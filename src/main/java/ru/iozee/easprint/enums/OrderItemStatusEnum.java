package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 21.10.2014
 */
public enum OrderItemStatusEnum {

  NEW("new", "Новый"),

  COMPLETE("complete", "Выполнен");

  private final String code;

  private final String name;

  OrderItemStatusEnum(String code, String name) {
    this.code = code;
    this.name = name;
  }

  public String getCode() {
    return code;
  }

  public String getName() {
    return name;
  }

}
