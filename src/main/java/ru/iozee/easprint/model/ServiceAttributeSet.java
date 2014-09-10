package ru.iozee.easprint.model;

import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;
import java.util.Set;

/**
 * The entries determines whether the attribute is shown on form for this kind of service
 *
 * @author izerenev
 *         Date: 03.09.2014
 */
@Entity
@Table(name = "service_attribute_set")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class ServiceAttributeSet extends NamedCommonEntity {

  /**
   * NULL if set is common or only for specified account
   */
  @ManyToOne
  @JoinColumn(name = "account")
  private Account account;

  @Column(name = "isOnlyOne")
  private boolean isOnlyOne;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "attributeSet")
  @BatchSize(size = 2)
  private Set<ServiceAttributeSetLink> attributeSetLinks;

  public Account getAccount() {
    return account;
  }

  public void setAccount(Account account) {
    this.account = account;
  }

  public boolean isOnlyOne() {
    return isOnlyOne;
  }

  public void setOnlyOne(boolean isOnlyOne) {
    this.isOnlyOne = isOnlyOne;
  }

  public Set<ServiceAttributeSetLink> getAttributeSetLinks() {
    return attributeSetLinks;
  }

  public void setAttributeSetLinks(Set<ServiceAttributeSetLink> attributeSetLinks) {
    this.attributeSetLinks = attributeSetLinks;
  }
}
