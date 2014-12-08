package ru.iozee.easprint.enums;

/**
 * @author izerenev
 *         Date: 09.10.2014
 */
public enum PrintOptionEnum {

  NO_PRINT("off", "без печати"),

  FULL_COLOR("fullColor", "полноцвет"),

  B_W("bw", "черно-белая"),

  CMYK("cmyk", "свои настройки");

  private final String name;

  private final String code;

  PrintOptionEnum(String code, String name) {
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
