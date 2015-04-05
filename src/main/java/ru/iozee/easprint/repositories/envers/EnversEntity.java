package ru.iozee.easprint.repositories.envers;

import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.RevisionEntity;
import ru.iozee.common.model.User;

import javax.persistence.*;

@Entity
@RevisionEntity(EnversListener.class)
@Table(name = "envers_custom")
@Access(AccessType.FIELD)
@Inheritance(strategy = InheritanceType.JOINED)
public class EnversEntity extends DefaultRevisionEntity {

  @ManyToOne
  @JoinColumn(name = "user", nullable = false)
  private User user;

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

}
