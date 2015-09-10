package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Service;

public interface ServiceDao extends CrudRepository<Service, Integer> {
}
