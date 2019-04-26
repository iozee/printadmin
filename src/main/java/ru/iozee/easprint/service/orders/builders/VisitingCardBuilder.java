package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderLaminationWork;
import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderVisitingCard;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class VisitingCardBuilder implements EntityBuilder<OrderVisitingCard> {
    @Override
    public OrderVisitingCard build() {
        OrderVisitingCard result = new OrderVisitingCard();
        result.setFacePrint(new OrderPrintWork());
        result.setBackPrint(new OrderPrintWork());
        result.setLamination(new OrderLaminationWork());
        return result;
    }

}
