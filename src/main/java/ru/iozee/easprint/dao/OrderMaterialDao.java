package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderMaterial;

public interface OrderMaterialDao extends CrudRepository<OrderMaterial, Integer> {
}
