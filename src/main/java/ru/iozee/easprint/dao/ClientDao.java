package ru.iozee.easprint.dao;

import org.springframework.data.querydsl.QueryDslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Client;

public interface ClientDao extends CrudRepository<Client, Integer>, QueryDslPredicateExecutor<Client> {
}
