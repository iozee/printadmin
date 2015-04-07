package ru.iozee.easprint.querydsl.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.StringPath;
import ru.iozee.common.model.NamedCommonEntity;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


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

