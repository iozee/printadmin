package ru.iozee.common.utils;

import ru.iozee.common.model.CommonEntity;

import java.lang.reflect.Field;

/**
 * @author izerenev
 *         Date: 03.06.2014
 */
public enum DataType {

  INT, VARCHAR, ENTITY;

  public static DataType getType(Class cls, String attrName) {
    Field attr = null;
    Class clz = cls;
    do {
      try {
        attr = clz.getDeclaredField(attrName);
        break;
      } catch (NoSuchFieldException e) {
        clz = cls.getSuperclass();
      }
    } while (clz.getSuperclass() != Object.class);
    if (attr == null) {
      throw new IllegalArgumentException("No attr named " + attrName + " found in class " + cls.getName());
    }
    if (attr.getType() == String.class) {
      return VARCHAR;
    } else if (attr.getType() == Integer.TYPE || attr.getType() == Integer.class) {
      return INT;
    } else if (isEntityType(attr.getType())) {
      return ENTITY;
    }
    throw new IllegalArgumentException("Unknown attr type for attr " + attrName + " of class " + cls.getName());
  }

  private static boolean isEntityType(Class<?> type) {
    return CommonEntity.class.isAssignableFrom(type);
  }
}
