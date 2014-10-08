package ru.iozee.easprint.view.orders.enums;

/**
 * @author izerenev
 *         Date: 23.09.2014
 */
public enum Orientation {
  NA(), LANDSCAPE("Альбомная"), PORTRAIT("Портретная");

  private String name;

  Orientation(String name) {
    this.name = name;
  }

  Orientation() {
  }

  public String getName() {
    return name;
  }
}
