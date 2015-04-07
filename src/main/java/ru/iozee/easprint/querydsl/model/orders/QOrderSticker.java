package ru.iozee.easprint.querydsl.model.orders;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.*;
import ru.iozee.easprint.model.orders.OrderSticker;
import ru.iozee.easprint.querydsl.model.*;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderSticker is a Querydsl query type for OrderSticker
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderSticker extends EntityPathBase<OrderSticker> {

    private static final long serialVersionUID = 640667104L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderSticker orderSticker = new QOrderSticker("orderSticker");

    public final QOrderItem _super;

    //inherited
    public final NumberPath<Integer> amount;

    //inherited
    public final StringPath comment;

    //inherited
    public final NumberPath<java.math.BigDecimal> cost;

    //inherited
    public final DateTimePath<java.util.Date> dateCreated;

    //inherited
    public final BooleanPath deleted;

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    //inherited
    public final NumberPath<Integer> id;

    public final QMaterial material;

    // inherited
    public final QOrder order;

    public final QOrderPrintWork print;

    // inherited
    public final QService service;

    // inherited
    public final QOrderItemStatus status;

    //inherited
    public final DateTimePath<java.util.Date> timeCreated;

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QOrderSticker(String variable) {
        this(OrderSticker.class, forVariable(variable), INITS);
    }

    public QOrderSticker(Path<? extends OrderSticker> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderSticker(PathMetadata<?> metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderSticker(PathMetadata<?> metadata, PathInits inits) {
        this(OrderSticker.class, metadata, inits);
    }

    public QOrderSticker(Class<? extends OrderSticker> type, PathMetadata<?> metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new QOrderItem(type, metadata, inits);
        this.amount = _super.amount;
        this.comment = _super.comment;
        this.cost = _super.cost;
        this.dateCreated = _super.dateCreated;
        this.deleted = _super.deleted;
        this.id = _super.id;
        this.material = inits.isInitialized("material") ? new QMaterial(forProperty("material")) : null;
        this.order = _super.order;
        this.print = inits.isInitialized("print") ? new QOrderPrintWork(forProperty("print")) : null;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

