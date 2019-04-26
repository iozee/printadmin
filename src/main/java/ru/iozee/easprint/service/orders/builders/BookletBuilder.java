package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderBooklet;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class BookletBuilder implements EntityBuilder<OrderBooklet> {
    @Override
    public OrderBooklet build() {
        OrderBooklet result = new OrderBooklet();
        result.setFacePrint(new OrderPrintWork());
        result.setBackPrint(new OrderPrintWork());
        return result;
    }

}
