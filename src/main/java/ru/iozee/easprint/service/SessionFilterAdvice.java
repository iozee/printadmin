package ru.iozee.easprint.service;

import org.hibernate.Session;
import org.springframework.stereotype.Service;

@Service
public class SessionFilterAdvice {

  public void setupFilter(Session session) {
//    Session currentSession = sessionFactory.getCurrentSession();
//    currentSession.enableFilter("deletedOrderItemFilter");
  }
}