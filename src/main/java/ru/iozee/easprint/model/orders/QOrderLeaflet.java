package ru.iozee.easprint.model.orders;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QOrderLeaflet is a Querydsl query type for OrderLeaflet
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QOrderLeaflet extends EntityPathBase<OrderLeaflet> {

    private static final long serialVersionUID = -1713626464L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderLeaflet orderLeaflet = new QOrderLeaflet("orderLeaflet");

    public final ru.iozee.easprint.model.QOrderItem _super;

    //inherited
    public final NumberPath<Integer> amount;

    public final ru.iozee.easprint.model.QOrderPrintWork backPrint;

    //inherited
    public final StringPath comment;

    //inherited
    public final NumberPath<java.math.BigDecimal> cost;

    //inherited
    public final DateTimePath<java.util.Date> dateCreated;

    //inherited
    public final BooleanPath deleted;

    public final ru.iozee.easprint.model.QOrderPrintWork facePrint;

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    //inherited
    public final NumberPath<Integer> id;

    public final ru.iozee.easprint.model.QMaterial material;

    // inherited
    public final ru.iozee.easprint.model.QOrder order;

    // inherited
    public final ru.iozee.easprint.model.QService service;

    // inherited
    public final ru.iozee.easprint.model.QOrderItemStatus status;

    //inherited
    public final DateTimePath<java.util.Date> timeCreated;

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QOrderLeaflet(String variable) {
        this(OrderLeaflet.class, forVariable(variable), INITS);
    }

    public QOrderLeaflet(Path<? extends OrderLeaflet> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderLeaflet(PathMetadata metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderLeaflet(PathMetadata metadata, PathInits inits) {
        this(OrderLeaflet.class, metadata, inits);
    }

    public QOrderLeaflet(Class<? extends OrderLeaflet> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new ru.iozee.easprint.model.QOrderItem(type, metadata, inits);
        this.amount = _super.amount;
        this.backPrint = inits.isInitialized("backPrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("backPrint")) : null;
        this.comment = _super.comment;
        this.cost = _super.cost;
        this.dateCreated = _super.dateCreated;
        this.deleted = _super.deleted;
        this.facePrint = inits.isInitialized("facePrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("facePrint")) : null;
        this.id = _super.id;
        this.material = inits.isInitialized("material") ? new ru.iozee.easprint.model.QMaterial(forProperty("material")) : null;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

