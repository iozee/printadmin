package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.common.dao.CriteriaDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientCriteria;

public interface ClientDao extends CrudRepository<Client, Integer>, CriteriaDao<Client, ClientCriteria> {
}
