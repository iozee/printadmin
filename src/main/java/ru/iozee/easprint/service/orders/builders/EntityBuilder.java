package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderItem;

/**
 * @author izerenev
 *         Date: 09.02.2015
 */
public interface EntityBuilder<T extends OrderItem> {

  T build();

}
