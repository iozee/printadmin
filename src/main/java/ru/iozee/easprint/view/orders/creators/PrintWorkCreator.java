package ru.iozee.easprint.view.orders.creators;

import ru.iozee.easprint.model.OrderPrint;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.PrintWork;
import ru.iozee.easprint.view.orders.enums.Side;

import java.util.List;

/**
 * Создатель записи о работе "Печать" по обложке, блоку или подложке (etc.).
 * Создает данные и по лицевой, и по обратной стороне.
 *
 * @author izerenev
 *         Date: 08.10.2014
 */
public class PrintWorkCreator extends ICreator<OrderPrint> {

  private Side side;

  public PrintWorkCreator(Side side) {
    this.side = side;
  }

  @Override
  public OrderPrint create(OrderDataAggregator aggregator) {
    OrderPrint orderPrint = new OrderPrint();
    orderPrint.setService(aggregator.getService());
    PrintWork printWork;
    switch (side) {
      case FACE:
        orderPrint.setFaceSide(true);
        printWork = aggregator.getFacePrintWork();
        break;
      case BACK:
        orderPrint.setFaceSide(false);
        printWork = aggregator.getBackPrintWork();
        break;
      default:
        throw new IllegalStateException();
    }
    boolean cmyk = false;
    switch (printWork.getPrintOption()) {
      case NO_PRINT:
        orderPrint.setNoPrint(true);
        break;
      case FULL_COLOR:
        orderPrint.setFullColor(true);
        break;
      case B_W:
        orderPrint.setBw(true);
        break;
      case CMYK:
        cmyk = true;
    }
    List<String> printColors = printWork.getColors();
    if (!printColors.isEmpty()) {
      if (printColors.contains("c")) {
        orderPrint.setC(true);
      }
      if (printColors.contains("m")) {
        orderPrint.setM(true);
      }
      if (printColors.contains("y")) {
        orderPrint.setY(true);
      }
      if (printColors.contains("k")) {
        orderPrint.setK(true);
      }
    } else if (cmyk) {
      throw new IllegalStateException("Print type is CMYK but no values are selected");
    }
    return orderPrint;
  }
}
