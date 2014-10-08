package ru.iozee.easprint.view.orders.enums;

/**
 * @author izerenev
 *         Date: 06.10.2014
 */
public enum ItemPart {
  ROOT,
  COVER,
  BLOCK,
  COVER_BACK;

  public static ItemPart getByValue(String value) {
    for (ItemPart type : ItemPart.values()) {
      if (type.name().equalsIgnoreCase(value)) {
        return type;
      }
    }
    return null;
  }
}
