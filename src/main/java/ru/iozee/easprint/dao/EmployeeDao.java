package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Employee;

public interface EmployeeDao extends CrudRepository<Employee, Integer> {
}
