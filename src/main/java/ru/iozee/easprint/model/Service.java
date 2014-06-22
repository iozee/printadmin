package ru.iozee.easprint.model;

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

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "service_machine",
      joinColumns = {@JoinColumn(name = "machineId")},
      inverseJoinColumns = {@JoinColumn(name = "serviceId")})
  private Set<Machine> machines;

  @Column(name = "price")
  private int price;

  @Column(name = "orderCount")
  private int orderCount;

  @ManyToOne
  @JoinColumn(name = "unit", nullable = false)
  private ServiceUnit unit;

  public Set<Machine> getMachines() {
    return machines;
  }

  public void setMachines(Set<Machine> machines) {
    this.machines = machines;
  }

  public int getPrice() {
    return price;
  }

  public void setPrice(int price) {
    this.price = price;
  }

  public int getOrderCount() {
    return orderCount;
  }

  public void setOrderCount(int orderCount) {
    this.orderCount = orderCount;
  }

  public ServiceUnit getUnit() {
    return unit;
  }

  public void setUnit(ServiceUnit unit) {
    this.unit = unit;
  }
}
