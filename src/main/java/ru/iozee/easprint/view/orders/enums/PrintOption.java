package ru.iozee.easprint.view.orders.enums;

/**
* @author izerenev
*         Date: 09.10.2014
*/
public enum PrintOption {
  NO_PRINT("off", "без печати"),
  FULL_COLOR("fullColor", "полноцвет"),
  B_W("bw", "черно-белая"),
  CMYK("cmyk", "свои настройки");

  private String name;

  private String code;

  PrintOption(String code, String name) {
    this.name = name;
    this.code = code;
  }

  @Override
  public String toString() {
    return name;
  }

  public String getCode() {
    return code;
  }
}
