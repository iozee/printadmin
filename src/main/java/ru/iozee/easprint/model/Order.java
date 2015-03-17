package ru.iozee.easprint.model;

import org.hibernate.annotations.*;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.enums.OrderStatusEnum;

import javax.persistence.*;
import javax.persistence.AccessType;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "orders")
@Access(AccessType.FIELD)

@Audited
@DynamicUpdate
@SelectBeforeUpdate

// soft delete
@SQLDelete(sql = "UPDATE orders SET deleted = 1 WHERE id = ?")
public class Order extends CommonEntity {

  @ManyToOne
  @JoinColumn(name = "clientId", nullable = false)
  private Client client;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "order")
  private Set<OrderItem> orderItems;

  @NotAudited
  @Formula("(SELECT COUNT(*) FROM order_item oi WHERE oi.orderId = id and oi.deleted = 0)")
  private int itemCount;

  @Column(name = "dateCreated", nullable = false)
  private Date dateCreated;

  @Column(name = "timeCreated", nullable = false)
  private Date timeCreated;

  @NotAudited
  @Formula("(SELECT IFNULL( (" +
      "SELECT CEILING( (" +
      "(" +
      "SELECT COUNT(*)" +
      "FROM order_item " +
      "INNER JOIN order_item_status " +
      "STATUS ON order_item.status = status.id " +
      "WHERE order_item.orderId = id " +
      "AND status.code AND order_item.deleted = 0 " +
      "IN (" +
      "'COMPLETE', 'GIVEN_TO_CLIENT'" +
      ") ) / (" +
      "SELECT COUNT( * ) " +
      "FROM order_item " +
      "WHERE order_item.orderId = id AND order_item.deleted = 0)" +
      ") * 100" +
      ")" +
      "), 0" +
      "))")
  private byte readiness;

  @Transient
  private OrderStatusEnum status;

  @NotAudited
  @Formula("(SELECT IFNULL((SELECT SUM(oi.cost) FROM order_item oi WHERE oi.orderId = id AND oi.deleted = 0), 0))")
  private BigDecimal cost;

  @Column(name = "orderId", nullable = false)
  private String orderId;

  public Date getDateCreated() {
    return dateCreated;
  }

  public void setDateCreated(Date dateCreated) {
    this.dateCreated = dateCreated;
  }

  public void setTimeCreated(Date timeCreated) {
    this.timeCreated = timeCreated;
  }

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public Set<OrderItem> getOrderItems() {
    return orderItems;
  }

  public void setOrderItems(Set<OrderItem> orderItems) {
    this.orderItems = orderItems;
  }

  public int getItemCount() {
    return itemCount;
  }

  public OrderStatusEnum getStatus() {
    if (readiness == 0) {
      status = OrderStatusEnum.NEW;
    } else if (readiness > 0 && readiness < 100) {
      status = OrderStatusEnum.IN_WORK;
    } else {
      status = OrderStatusEnum.COMPLETE;
    }
    return status;
  }

  public Date getTimeCreated() {
    return timeCreated;
  }

  public byte getReadiness() {
    return readiness;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }
}
