package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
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
@Table(name = "machine")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Machine extends NamedCommonEntity {
}
