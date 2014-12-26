package ru.iozee.easprint.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author izerenev
 *         Date: 12.10.2014
 */
@Component
public class DaoHolder {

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

  public OrderNotebookDao getOrderNotebookDao() {
    return orderNotebookDao;
  }

  public OrderBannerDao getOrderBannerDao() {
    return orderBannerDao;
  }

  public OrderVisitingCardDao getOrderVisitingCardDao() {
    return orderVisitingCardDao;
  }

  public OrderBrochureDao getOrderBrochureDao() {
    return orderBrochureDao;
  }

  public OrderLeafletDao getOrderLeafletDao() {
    return orderLeafletDao;
  }
}
