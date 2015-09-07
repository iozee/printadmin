package ru.iozee;

import org.junit.After;
import org.junit.Before;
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
import ru.iozee.easprint.service.OrderCriteria;
import ru.iozee.easprint.service.OrderService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration({"classpath:/config/spring/applicationContext.xml", "classpath:/config/spring/security.xml"})
@WebAppConfiguration
@Transactional(readOnly = true)
public class TestTest {

  @Autowired
  @Lazy
  private AuthenticationManager authenticationManager;

  @Autowired
  @Lazy
  private OrderService orderService;

  @Before
  public void setUp() {
    login("igor", "qqqq");
  }

  @After
  public void tearDown() {
    SecurityContextHolder.clearContext();
  }

  @org.junit.Test
  public void testMeFirst() {
//    System.out.println(new QOrderRepository().getAll().size());
//    assertEquals(1, 1);
    orderService.getAllByCriteria(new OrderCriteria());
    orderService.getCountByCriteria(new OrderCriteria());
  }

  private void login(String name, String password) {
    Authentication auth = new UsernamePasswordAuthenticationToken(name, password);
    SecurityContextHolder.getContext().setAuthentication(authenticationManager.authenticate(auth));
  }

}
