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
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.service.OrderSearchBean;
import ru.iozee.easprint.service.OrderService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration({"classpath:/config/spring/applicationContext.xml", "classpath:/config/spring/security.xml"})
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
//    System.out.println(new QOrderHibernateCriteria().getAll().size());
//    assertEquals(1, 1);
    orderService.getAllByCriteria(new OrderSearchBean());
    OrderSearchBean searchBean = new OrderSearchBean();
    searchBean.setOrderId("111");
    orderService.getAllByCriteria(searchBean);
  }

  private void login(String name, String password) {
    Authentication auth = new UsernamePasswordAuthenticationToken(name, password);
    SecurityContextHolder.getContext().setAuthentication(authenticationManager.authenticate(auth));
  }

}
