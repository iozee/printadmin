package ru.iozee.easprint.querydsl.model.orders;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.*;
import ru.iozee.easprint.model.orders.OrderLeaflet;
import ru.iozee.easprint.querydsl.model.*;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderLeaflet is a Querydsl query type for OrderLeaflet
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderLeaflet extends EntityPathBase<OrderLeaflet> {

    private static final long serialVersionUID = -1713626464L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderLeaflet orderLeaflet = new QOrderLeaflet("orderLeaflet");

    public final QOrderItem _super;

    //inherited
    public final NumberPath<Integer> amount;

    public final QOrderPrintWork backPrint;

    //inherited
    public final StringPath comment;

    //inherited
    public final NumberPath<java.math.BigDecimal> cost;

    //inherited
    public final DateTimePath<java.util.Date> dateCreated;

    //inherited
    public final BooleanPath deleted;

    public final QOrderPrintWork facePrint;

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    //inherited
    public final NumberPath<Integer> id;

    public final QMaterial material;

    // inherited
    public final QOrder order;

    // inherited
    public final QService service;

    // inherited
    public final QOrderItemStatus status;

    //inherited
    public final DateTimePath<java.util.Date> timeCreated;

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QOrderLeaflet(String variable) {
        this(OrderLeaflet.class, forVariable(variable), INITS);
    }

    public QOrderLeaflet(Path<? extends OrderLeaflet> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderLeaflet(PathMetadata<?> metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderLeaflet(PathMetadata<?> metadata, PathInits inits) {
        this(OrderLeaflet.class, metadata, inits);
    }

    public QOrderLeaflet(Class<? extends OrderLeaflet> type, PathMetadata<?> metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new QOrderItem(type, metadata, inits);
        this.amount = _super.amount;
        this.backPrint = inits.isInitialized("backPrint") ? new QOrderPrintWork(forProperty("backPrint")) : null;
        this.comment = _super.comment;
        this.cost = _super.cost;
        this.dateCreated = _super.dateCreated;
        this.deleted = _super.deleted;
        this.facePrint = inits.isInitialized("facePrint") ? new QOrderPrintWork(forProperty("facePrint")) : null;
        this.id = _super.id;
        this.material = inits.isInitialized("material") ? new QMaterial(forProperty("material")) : null;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

