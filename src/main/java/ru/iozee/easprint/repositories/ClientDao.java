package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Client;

public interface ClientDao extends CrudRepository<Client, Integer> {
}
