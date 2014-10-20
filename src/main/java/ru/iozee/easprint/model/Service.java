package ru.iozee.easprint.model;

import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "service")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Service extends NamedCommonEntity {

  @ManyToOne
  @JoinColumn(name = "parent", nullable = true)
  private Service parent;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "parent")
  @BatchSize(size = 2)
  private Set<Service> subServices;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "service_service_work",
      joinColumns = {@JoinColumn(name = "service")},
      inverseJoinColumns = {@JoinColumn(name = "work")})
  private Set<Work> workSet;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "service_service_attribute",
      joinColumns = {@JoinColumn(name = "service")},
      inverseJoinColumns = {@JoinColumn(name = "attribute")})
  private Set<ServiceAttribute> attributes;

  /**
   * ROOT, COVER, BLOCK, COVER_BACK
   */
  @Column(name = "type")
  private String type;

  @Column(name = "code")
  private String code;

  public Service getParent() {
    return parent;
  }

  public void setParent(Service parent) {
    this.parent = parent;
  }

  public Set<Service> getSubServices() {
    return subServices;
  }

  public void setSubServices(Set<Service> subServices) {
    this.subServices = subServices;
  }

  public Set<Work> getWorkSet() {
    return workSet;
  }

  public void setWorkSet(Set<Work> workSet) {
    this.workSet = workSet;
  }

  public Set<ServiceAttribute> getAttributes() {
    return attributes;
  }

  public void setAttributes(Set<ServiceAttribute> attributes) {
    this.attributes = attributes;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }
}
