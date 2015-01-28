package ru.iozee.easprint.service.orders.builders;

import ru.iozee.easprint.model.OrderPrintWork;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.service.orders.helpers.PrintWork;
import ru.iozee.easprint.enums.SideEnum;

import java.util.List;

/**
 * Создатель записи о работе "Печать" по обложке, блоку или подложке (etc.).
 * Создает данные и по лицевой, и по обратной стороне.
 *
 * @author izerenev
 *         Date: 08.10.2014
 */
public class PrintWorkBuilder implements PlainBuilder<OrderPrintWork> {

  private final SideEnum side;

  public PrintWorkBuilder(SideEnum side) {
    this.side = side;
  }

  @Override
  public OrderPrintWork buildEntity(OrderDataAggregator aggregator) {

    OrderPrintWork orderPrintWork = new OrderPrintWork();
    PrintWork printWork;

    switch (side) {
      case FACE:
        orderPrintWork.setIsFaceSide(true);
        printWork = aggregator.getFacePrintWork();
        break;
      case BACK:
        orderPrintWork.setIsFaceSide(false);
        printWork = aggregator.getBackPrintWork();
        break;
      default:
        throw new IllegalStateException();
    }
    boolean cmyk = false;
    switch (printWork.getPrintOption()) {
      case NO_PRINT:
        return null;
      case FULL_COLOR:
        orderPrintWork.setFullColor(true);
        break;
      case B_W:
        orderPrintWork.setBw(true);
        break;
      case CMYK:
        cmyk = true;
    }

    orderPrintWork.setService(aggregator.getService());

    List<String> printColors = printWork.getColors();
    if (!printColors.isEmpty()) {
      if (printColors.contains("c")) {
        orderPrintWork.setC(true);
      }
      if (printColors.contains("m")) {
        orderPrintWork.setM(true);
      }
      if (printColors.contains("y")) {
        orderPrintWork.setY(true);
      }
      if (printColors.contains("k")) {
        orderPrintWork.setK(true);
      }
    } else if (cmyk) {
      throw new IllegalStateException("Print type is CMYK but no values are selected");
    }
    return orderPrintWork;
  }

  @Override
  public OrderDataAggregator buildAggregator(OrderPrintWork orderItem) {
    return null;
  }
}
