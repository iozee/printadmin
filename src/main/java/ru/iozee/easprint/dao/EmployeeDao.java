package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.Employee;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class EmployeeDao extends HibernateDaoImpl<Employee> {
}
