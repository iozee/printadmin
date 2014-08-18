package ru.iozee.easprint;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
public interface EAPrintConsts {
  interface OrderStatusCode {
    String NEW = "new";
    String COMPLETE = "complete";
    String GIVEN_TO_CLIENT = "givenToClient";
    String IN_WORK = "inWork";
  }

  interface OrderItemStatusCode {
    String NEW = "new";
    String COMPLETE = "complete";
    String IN_WORK = "inWork";
  }

  interface ServiceUnitCode {
    String SQUARE_METER = "squareMeter";
    String PIECE = "piece";
  }
}
