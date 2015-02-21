package ru.iozee.common.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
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
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class Role extends NamedCommonEntity {
}
