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

  public OrderNotebookDao getOrderNotebookDao() {
    return orderNotebookDao;
  }
}
