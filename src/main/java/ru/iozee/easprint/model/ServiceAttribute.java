package ru.iozee.easprint.model;

import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import org.hibernate.annotations.Cache;
import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 04.09.2014
 */
@Entity
@Table(name = "service_attribute")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class ServiceAttribute extends NamedCommonEntity {

  @Column(name = "title")
  private String title;

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }
}