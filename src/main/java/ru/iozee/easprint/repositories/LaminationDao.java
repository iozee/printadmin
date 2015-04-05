package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Lamination;

public interface LaminationDao extends CrudRepository<Lamination, Integer> {
}
