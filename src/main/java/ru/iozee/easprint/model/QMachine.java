package ru.iozee.easprint.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.StringPath;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QMachine is a Querydsl query type for Machine
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QMachine extends EntityPathBase<Machine> {

    private static final long serialVersionUID = 1751299951L;

    public static final QMachine machine = new QMachine("machine");

    public final ru.iozee.common.model.QNamedCommonEntity _super = new ru.iozee.common.model.QNamedCommonEntity(this);

    //inherited
    public final NumberPath<Integer> id = _super.id;

    //inherited
    public final StringPath name = _super.name;

    public QMachine(String variable) {
        super(Machine.class, forVariable(variable));
    }

    public QMachine(Path<? extends Machine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMachine(PathMetadata<?> metadata) {
        super(Machine.class, metadata);
    }

}

