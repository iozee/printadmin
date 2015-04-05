package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Machine;

public interface MachineDao extends CrudRepository<Machine, Integer> {
}
