package ru.iozee.common.model;

import static com.mysema.query.types.PathMetadataFactory.*;

import com.mysema.query.types.path.*;

import com.mysema.query.types.PathMetadata;
import javax.annotation.Generated;
import com.mysema.query.types.Path;


/**
 * QNamedCommonEntity is a Querydsl query type for NamedCommonEntity
 */
@Generated("com.mysema.query.codegen.SupertypeSerializer")
public class QNamedCommonEntity extends EntityPathBase<NamedCommonEntity> {

    private static final long serialVersionUID = -316552412L;

    public static final QNamedCommonEntity namedCommonEntity = new QNamedCommonEntity("namedCommonEntity");

    public final QCommonEntity _super = new QCommonEntity(this);

    //inherited
    public final NumberPath<Integer> id = _super.id;

    public final StringPath name = createString("name");

    public QNamedCommonEntity(String variable) {
        super(NamedCommonEntity.class, forVariable(variable));
    }

    public QNamedCommonEntity(Path<? extends NamedCommonEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNamedCommonEntity(PathMetadata<?> metadata) {
        super(NamedCommonEntity.class, metadata);
    }

}

