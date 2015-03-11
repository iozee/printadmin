package ru.iozee.common.model;

import org.hibernate.annotations.Immutable;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;


/**
 * @author izerenev
 *         Date: 06.03.14
 */
@Entity
@Table(name = "role", uniqueConstraints = {@UniqueConstraint(columnNames = "name")})
@Immutable
public class Role extends NamedCommonEntity {
}
