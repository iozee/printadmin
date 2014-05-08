package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.model.Employee;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class EmployeeDao extends CommonDaoImpl<Employee> {
  @Override
  protected Class<Employee> getEntityClass() {
    return Employee.class;
  }
}
