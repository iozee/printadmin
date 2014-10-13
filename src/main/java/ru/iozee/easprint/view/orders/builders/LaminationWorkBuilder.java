package ru.iozee.easprint.view.orders.builders;

import ru.iozee.easprint.model.OrderLaminationWork;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.enums.Side;

/**
 * @author izerenev
 *         Date: 13.10.2014
 */
public class LaminationWorkBuilder extends EntityBuilder<OrderLaminationWork> {

  private Side side;

  public LaminationWorkBuilder() {
  }

  public LaminationWorkBuilder(Side side) {
    this.side = side;
  }

  @Override
  protected OrderLaminationWork buildEntity(OrderDataAggregator aggregator) {
    OrderLaminationWork laminationWork = new OrderLaminationWork();

    laminationWork.setOrderItem(aggregator.getOrderItem());

    if (side == null) {
      laminationWork.setBothSide(true);
    } else {
      switch (side) {
        case FACE:
          laminationWork.setFaceSide(true);
          break;
        case BACK:
          laminationWork.setFaceSide(false);
          break;
        default:
          throw new IllegalStateException();
      }
    }

    return laminationWork;
  }
}
