package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 06.10.2014
 */
public enum ProductPartEnum {

  ROOT,

  COVER,

  BLOCK,

  COVER_BACK;

  public static ProductPartEnum getByValue(String value) {
    for (ProductPartEnum type : ProductPartEnum.values()) {
      if (type.name().equalsIgnoreCase(value)) {
        return type;
      }
    }
    return null;
  }
}
