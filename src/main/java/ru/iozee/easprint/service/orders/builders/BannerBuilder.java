package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderBanner;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class BannerBuilder implements EntityBuilder<OrderBanner> {
    @Override
    public OrderBanner build() {
        OrderBanner result = new OrderBanner();
        result.setPrint(new OrderPrintWork());
        return result;
    }

}
