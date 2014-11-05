package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 21.10.2014
 */
public enum OrderItemStatusEnum {

  NEW("new", "Новый"),

  COMPLETE("complete", "Выполнен"),

  IN_WORK("inWork", "В работе");

  private String code;

  private String name;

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

  public static OrderItemStatusEnum getByCode(String code) {
    for (OrderItemStatusEnum type : OrderItemStatusEnum.values()) {
      if (type.code.equals(code)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Order item status not found by code " + code);
  }
}
