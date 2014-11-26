package ru.iozee.easprint.model;

import org.hibernate.annotations.Polymorphism;
import org.hibernate.annotations.PolymorphismType;
import ru.iozee.common.model.User;

import javax.persistence.*;

/**
 * Class representing a user for PrintAdmin project.
 *
 * @author izerenev
 *         Date: 03.09.2014
 */
@Entity
@Table(name = "print_user")
@Access(AccessType.FIELD)
@PrimaryKeyJoinColumn(name = "id")
@Polymorphism(type = PolymorphismType.EXPLICIT)
public class PrintUser extends User {

  @ManyToOne
  @JoinColumn(name = "account", nullable = false)
  private Account account;

  public Account getAccount() {
    return account;
  }

  public void setAccount(Account account) {
    this.account = account;
  }
}
