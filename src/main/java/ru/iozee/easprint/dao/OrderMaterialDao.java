package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.OrderMaterial;

/**
 * @author izerenev
 *         Date: 28.09.2014
 */
@Repository
public class OrderMaterialDao extends HibernateDaoImpl<OrderMaterial> {
}
