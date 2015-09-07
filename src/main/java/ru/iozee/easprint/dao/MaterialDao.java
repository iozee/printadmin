package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.Material;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Repository
public class MaterialDao extends HibernateDaoImpl<Material> {
}
