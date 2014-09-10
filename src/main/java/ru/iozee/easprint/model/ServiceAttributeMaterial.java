package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 22.08.2014
 */
@Entity
@Table(name = "service_attribute_material")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class ServiceAttributeMaterial extends NamedCommonEntity {
}
