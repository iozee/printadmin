package ru.iozee;

import lombok.extern.java.Log;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.model.Role;
import ru.iozee.easprint.enums.OrderStatusEnum;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.service.OrderCriteria;
import ru.iozee.easprint.service.OrderService;

import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration({"classpath:/config/spring/applicationContext.xml", "classpath:/config/spring/security.xml"})
@WebAppConfiguration
@Transactional(readOnly = true)
@Log
public class TestTest {

  @Autowired
  @Lazy
  private AuthenticationManager authenticationManager;

  @Autowired
  @Lazy
  private OrderService orderService;

  @Autowired
  @Lazy
  private ClientService clientService;

  @Autowired
  @Lazy
  private SessionFactory sessionFactory;

  @Before
  public void setUp() {
    login("igor", "qqqq");
  }

  @After
  public void tearDown() {
    SecurityContextHolder.clearContext();
  }

  @Test
  public void testOrderCriteria() {
    List<Order> filtered = orderService.getAllByCriteria(OrderCriteria.builder().status(OrderStatusEnum.IN_WORK).orderId("11").build());
    List<Order> unfiltered = orderService.getAllByCriteria(new OrderCriteria());
    Assert.assertTrue(filtered.size() < unfiltered.size());
  }

  @Test
  public void testClient() {
    Client client = clientService.getAll().iterator().next();
    orderService.getOrdersByClient(client);
  }

  @Test
  public void test1LevelCache() {
    Session session = sessionFactory.getCurrentSession();
    Order order1 = session.get(Order.class, 46);
    Order order2 = session.get(Order.class, 46);
    Assert.assertEquals(order1, order2);
  }

  public void test2LevelCache1() {
    log.info("Testing 2 level cache (1)...");
    Session session = sessionFactory.getCurrentSession();
    session.get(Role.class, 1);
  }

  public void test2LevelCache2() {
    log.info("Testing 2 level cache (2)...");
    Session session = sessionFactory.getCurrentSession();
    session.get(Role.class, 1);
  }

  private void login(String name, String password) {
    Authentication auth = new UsernamePasswordAuthenticationToken(name, password);
    SecurityContextHolder.getContext().setAuthentication(authenticationManager.authenticate(auth));
  }

}
