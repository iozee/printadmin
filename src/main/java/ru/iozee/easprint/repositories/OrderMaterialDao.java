package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderMaterial;

public interface OrderMaterialDao extends CrudRepository<OrderMaterial, Integer> {
}
