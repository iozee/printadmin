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

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "service_machine",
      joinColumns = {@JoinColumn(name = "machineId")},
      inverseJoinColumns = {@JoinColumn(name = "serviceId")})
  private Set<Machine> machines;

  @Column(name = "price")
  private Integer price;

  @Column(name = "orderCount")
  private int orderCount;

  @ManyToOne
  @JoinColumn(name = "unit", nullable = false)
  private ServiceUnit unit;

  @ManyToOne
  @JoinColumn(name = "color")
  private ServiceAttributeColor color;

  @Column(name = "sizeW")
  private Integer sizeW;

  @Column(name = "sizeH")
  private Integer sizeH;

  @ManyToOne
  @JoinColumn(name = "density")
  private ServiceAttributeDensity density;

  @Column(name = "resolution")
  private Integer resolution;

  @ManyToOne
  @JoinColumn(name = "format")
  private ServiceAttributeFormat format;

  @ManyToOne
  @JoinColumn(name = "material")
  private ServiceAttributeMaterial material;

  @Column(name = "description")
  private String description;

  @ManyToOne
  @JoinColumn(name = "attributeSet", nullable = false)
  private ServiceAttributeSet attributeSet;

  @Column(name = "summaryName", nullable = false)
  private String summaryName;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "service")
  @BatchSize(size = 2)
  private Set<ServiceAmountPrice> serviceAmountPrices;

  public Set<Machine> getMachines() {
    return machines;
  }

  public void setMachines(Set<Machine> machines) {
    this.machines = machines;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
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

  public ServiceAttributeColor getColor() {
    return color;
  }

  public void setColor(ServiceAttributeColor color) {
    this.color = color;
  }

  public Integer getSizeW() {
    return sizeW;
  }

  public void setSizeW(Integer sizeW) {
    this.sizeW = sizeW;
  }

  public Integer getSizeH() {
    return sizeH;
  }

  public void setSizeH(Integer sizeH) {
    this.sizeH = sizeH;
  }

  public ServiceAttributeFormat getFormat() {
    return format;
  }

  public void setFormat(ServiceAttributeFormat format) {
    this.format = format;
  }

  public ServiceAttributeDensity getDensity() {
    return density;
  }

  public void setDensity(ServiceAttributeDensity density) {
    this.density = density;
  }

  public Integer getResolution() {
    return resolution;
  }

  public void setResolution(Integer resolution) {
    this.resolution = resolution;
  }

  public ServiceAttributeMaterial getMaterial() {
    return material;
  }

  public void setMaterial(ServiceAttributeMaterial material) {
    this.material = material;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Set<ServiceAmountPrice> getServiceAmountPrices() {
    return serviceAmountPrices;
  }

  public void setServiceAmountPrices(Set<ServiceAmountPrice> serviceAmountPrices) {
    this.serviceAmountPrices = serviceAmountPrices;
  }

  public String getSummaryName() {
    return summaryName;
  }

  public void setSummaryName(String summaryName) {
    this.summaryName = summaryName;
  }

  public ServiceAttributeSet getAttributeSet() {
    return attributeSet;
  }

  public void setAttributeSet(ServiceAttributeSet attributeSet) {
    this.attributeSet = attributeSet;
  }
}
