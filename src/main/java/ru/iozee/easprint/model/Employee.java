package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "employee")
@Access(AccessType.FIELD)
public class Employee extends NamedCommonEntity {
}
