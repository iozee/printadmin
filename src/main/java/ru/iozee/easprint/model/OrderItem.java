package ru.iozee.easprint.model;

import org.hibernate.annotations.*;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;
import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;
import javax.persistence.AccessType;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author izerenev
 *         Date: 16.05.2014
 */
@Entity
@Table(name = "order_item")
@Access(AccessType.FIELD)
@Inheritance(strategy = InheritanceType.JOINED)

@Audited
@DynamicUpdate
@SelectBeforeUpdate

@SQLDelete(sql = "UPDATE order_item SET deleted = 1 WHERE id = ?")

@FilterDef(name = "deletedOrderItemFilter", defaultCondition = "deleted = 0")
@Filter(name = "deletedOrderItemFilter", condition = "deleted = 0")
public abstract class OrderItem extends CommonEntity {

  @ManyToOne
  @JoinColumn(name = "orderId", nullable = false)
  @NotAudited
  private Order order;

  @ManyToOne
  @JoinColumn(name = "serviceId", nullable = false)
  @NotAudited
  private Service service;

  @ManyToOne
  @JoinColumn(name = "status", nullable = false)
  @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
  private OrderItemStatus status;

  @Column(name = "amount", nullable = false)
  private Integer amount;

  @Column(name = "cost", nullable = false)
  private BigDecimal cost;

  @Column(name = "comment")
  private String comment;

  @Column(name = "dateCreated", nullable = false)
  private Date dateCreated;

  @Column(name = "timeCreated", nullable = false)
  private Date timeCreated;

  @Column(name = "deleted")
  @NotAudited
  private boolean deleted;

  public void setDateCreated(Date dateCreated) {
    this.dateCreated = dateCreated;
  }

  public void setTimeCreated(Date timeCreated) {
    this.timeCreated = timeCreated;
  }

  public Date getTimeCreated() {
    return timeCreated;
  }

  public Date getDateCreated() {
    return dateCreated;
  }

  public Integer getAmount() {
    return amount;
  }

  public void setAmount(Integer amount) {
    this.amount = amount;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public OrderItemStatus getStatus() {
    return status;
  }

  public void setStatus(OrderItemStatus status) {
    this.status = status;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public void setCost(BigDecimal cost) {
    this.cost = cost;
  }

  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public boolean isDeleted() {
    return deleted;
  }
}
