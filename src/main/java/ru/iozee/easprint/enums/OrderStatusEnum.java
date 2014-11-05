package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 21.10.2014
 */
public enum OrderStatusEnum {

  NEW("new"),

  COMPLETE("complete"),

  GIVEN_TO_CLIENT("givenToClient"),

  IN_WORK("inWork");

  private String code;

  OrderStatusEnum(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }

  public static OrderStatusEnum getByCode(String code) {
    for (OrderStatusEnum type : OrderStatusEnum.values()) {
      if (type.code.equals(code)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Order status not found by code " + code);
  }
}
