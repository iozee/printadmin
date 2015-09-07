package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.Lamination;

@Repository
public class LaminationHibernateDao extends HibernateDaoImpl<Lamination> {
}
