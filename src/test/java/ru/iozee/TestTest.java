package ru.iozee;

import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration({"classpath:/config/spring/applicationContext.xml", "classpath:/config/spring/security.xml"})
@Transactional
public class TestTest {

  @Autowired
  private AuthenticationManager authenticationManager;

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
  }

  private void login(String name, String password) {
//    Authentication auth = new UsernamePasswordAuthenticationToken(name, password);
//    SecurityContextHolder.getContext().setAuthentication(authenticationManager.authenticate(auth));
  }

}
