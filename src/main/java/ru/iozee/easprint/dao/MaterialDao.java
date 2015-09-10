package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Material;

public interface MaterialDao extends CrudRepository<Material, Integer> {
}
