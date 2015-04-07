package ru.iozee.easprint.querydsl.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import ru.iozee.common.model.CommonEntity;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QCommonEntity is a Querydsl query type for CommonEntity
 */
@Generated("com.mysema.query.codegen.SupertypeSerializer")
public class QCommonEntity extends EntityPathBase<CommonEntity> {

    private static final long serialVersionUID = 1162379249L;

    public static final QCommonEntity commonEntity = new QCommonEntity("commonEntity");

    public final NumberPath<Integer> id = createNumber("id", Integer.class);

    public QCommonEntity(String variable) {
        super(CommonEntity.class, forVariable(variable));
    }

    public QCommonEntity(Path<? extends CommonEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCommonEntity(PathMetadata<?> metadata) {
        super(CommonEntity.class, metadata);
    }

}

