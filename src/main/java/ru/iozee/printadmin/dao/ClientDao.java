package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.Client;
import ru.iozee.printadmin.service.ClientCriteria;

public interface ClientDao extends CrudRepository<Client, Integer>, CriteriaDao<Client, ClientCriteria> {
}
