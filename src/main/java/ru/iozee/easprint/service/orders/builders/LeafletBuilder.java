package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderLeaflet;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class LeafletBuilder implements EntityBuilder<OrderLeaflet> {
    @Override
    public OrderLeaflet build() {
        OrderLeaflet result = new OrderLeaflet();
        result.setFacePrint(new OrderPrintWork());
        result.setBackPrint(new OrderPrintWork());
        return result;
    }

}
