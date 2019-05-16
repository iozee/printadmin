package ru.iozee.printadmin.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.iozee.printadmin.dao.MySortOrder;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class CommonCriteria implements ICriteria {

    private int limit;

    private int offset;

    private String sortField;

    private MySortOrder sortOrder;

}
