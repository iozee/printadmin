package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderSticker;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class StickerBuilder implements EntityBuilder<OrderSticker> {
    @Override
    public OrderSticker build() {
        OrderSticker result = new OrderSticker();
        result.setPrint(new OrderPrintWork());
        return result;
    }

}
