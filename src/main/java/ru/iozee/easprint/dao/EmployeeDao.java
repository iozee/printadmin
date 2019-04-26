package ru.iozee.easprint.dao;

import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Employee;

import javax.persistence.QueryHint;

public interface EmployeeDao extends CrudRepository<Employee, Integer> {

    @QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
    @Override
    Iterable<Employee> findAll();

}
