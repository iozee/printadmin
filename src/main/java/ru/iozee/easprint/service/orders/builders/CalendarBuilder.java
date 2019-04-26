package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.model.orders.OrderCalendar;

/**
 * @author izerenev
 * Date: 09.02.2015
 */
public class CalendarBuilder implements EntityBuilder<OrderCalendar> {

    @Override
    public OrderCalendar build() {
        OrderCalendar result = new OrderCalendar();
        result.setCoverFacePrint(new OrderPrintWork());
        result.setCoverBackPrint(new OrderPrintWork());
        result.setCoverBackFacePrint(new OrderPrintWork());
        result.setCoverBackBackPrint(new OrderPrintWork());
        return result;
    }

}
