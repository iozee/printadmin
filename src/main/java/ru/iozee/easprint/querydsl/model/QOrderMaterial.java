package ru.iozee.easprint.querydsl.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.PathInits;
import ru.iozee.easprint.model.OrderMaterial;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderMaterial is a Querydsl query type for OrderMaterial
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderMaterial extends EntityPathBase<OrderMaterial> {

    private static final long serialVersionUID = 2104137661L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderMaterial orderMaterial = new QOrderMaterial("orderMaterial");

    public final QCommonEntity _super = new QCommonEntity(this);

    //inherited
    public final NumberPath<Integer> id = _super.id;

    public final QMaterial material;

    public final QService service;

    public QOrderMaterial(String variable) {
        this(OrderMaterial.class, forVariable(variable), INITS);
    }

    public QOrderMaterial(Path<? extends OrderMaterial> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderMaterial(PathMetadata<?> metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderMaterial(PathMetadata<?> metadata, PathInits inits) {
        this(OrderMaterial.class, metadata, inits);
    }

    public QOrderMaterial(Class<? extends OrderMaterial> type, PathMetadata<?> metadata, PathInits inits) {
        super(type, metadata, inits);
        this.material = inits.isInitialized("material") ? new QMaterial(forProperty("material")) : null;
        this.service = inits.isInitialized("service") ? new QService(forProperty("service")) : null;
    }

}

