package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "order")
@Access(AccessType.FIELD)
public class Order extends CommonEntity {
}
