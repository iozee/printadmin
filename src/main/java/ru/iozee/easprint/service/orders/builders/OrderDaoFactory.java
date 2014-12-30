package ru.iozee.easprint.service.orders.builders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.iozee.common.dao.CommonDao;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 12.10.2014
 */
@Component
public class OrderDaoFactory {

  @Autowired
  private OrderNotebookDao orderNotebookDao;

  @Autowired
  private OrderBannerDao orderBannerDao;

  @Autowired
  private OrderVisitingCardDao orderVisitingCardDao;

  @Autowired
  private OrderBrochureDao orderBrochureDao;

  @Autowired
  private OrderLeafletDao orderLeafletDao;

  public CommonDao<? extends CommonEntity> getDaoByService(ServiceEnum service) {
    switch (service) {
      case NOTEBOOK:
        return orderNotebookDao;
      case BANNER:
        return orderBannerDao;
      case VISITING_CARD:
        return orderVisitingCardDao;
      case BROCHURE:
        return orderBrochureDao;
      case LEAFLET:
        return orderLeafletDao;
    }
    throw new IllegalArgumentException();
  }
}
