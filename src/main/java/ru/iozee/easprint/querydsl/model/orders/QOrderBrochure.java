package ru.iozee.easprint.querydsl.model.orders;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.*;
import ru.iozee.easprint.model.orders.OrderBrochure;
import ru.iozee.easprint.querydsl.model.*;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderBrochure is a Querydsl query type for OrderBrochure
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderBrochure extends EntityPathBase<OrderBrochure> {

    private static final long serialVersionUID = 1514500065L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderBrochure orderBrochure = new QOrderBrochure("orderBrochure");

    public final QOrderItem _super;

    //inherited
    public final NumberPath<Integer> amount;

    public final QMaterial blockMaterial;

    //inherited
    public final StringPath comment;

    //inherited
    public final NumberPath<java.math.BigDecimal> cost;

    public final QOrderPrintWork coverBackBackPrint;

    public final QOrderPrintWork coverBackFacePrint;

    public final QLamination coverBackLamination;

    public final QMaterial coverBackMaterial;

    public final QOrderPrintWork coverBackPrint;

    public final QOrderPrintWork coverFacePrint;

    public final QLamination coverLamination;

    public final QMaterial coverMaterial;

    //inherited
    public final DateTimePath<java.util.Date> dateCreated;

    //inherited
    public final BooleanPath deleted;

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    //inherited
    public final NumberPath<Integer> id;

    // inherited
    public final QOrder order;

    public final NumberPath<Integer> pageCount = createNumber("pageCount", Integer.class);

    // inherited
    public final QService service;

    // inherited
    public final QOrderItemStatus status;

    //inherited
    public final DateTimePath<java.util.Date> timeCreated;

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QOrderBrochure(String variable) {
        this(OrderBrochure.class, forVariable(variable), INITS);
    }

    public QOrderBrochure(Path<? extends OrderBrochure> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderBrochure(PathMetadata<?> metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderBrochure(PathMetadata<?> metadata, PathInits inits) {
        this(OrderBrochure.class, metadata, inits);
    }

    public QOrderBrochure(Class<? extends OrderBrochure> type, PathMetadata<?> metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new QOrderItem(type, metadata, inits);
        this.amount = _super.amount;
        this.blockMaterial = inits.isInitialized("blockMaterial") ? new QMaterial(forProperty("blockMaterial")) : null;
        this.comment = _super.comment;
        this.cost = _super.cost;
        this.coverBackBackPrint = inits.isInitialized("coverBackBackPrint") ? new QOrderPrintWork(forProperty("coverBackBackPrint")) : null;
        this.coverBackFacePrint = inits.isInitialized("coverBackFacePrint") ? new QOrderPrintWork(forProperty("coverBackFacePrint")) : null;
        this.coverBackLamination = inits.isInitialized("coverBackLamination") ? new QLamination(forProperty("coverBackLamination")) : null;
        this.coverBackMaterial = inits.isInitialized("coverBackMaterial") ? new QMaterial(forProperty("coverBackMaterial")) : null;
        this.coverBackPrint = inits.isInitialized("coverBackPrint") ? new QOrderPrintWork(forProperty("coverBackPrint")) : null;
        this.coverFacePrint = inits.isInitialized("coverFacePrint") ? new QOrderPrintWork(forProperty("coverFacePrint")) : null;
        this.coverLamination = inits.isInitialized("coverLamination") ? new QLamination(forProperty("coverLamination")) : null;
        this.coverMaterial = inits.isInitialized("coverMaterial") ? new QMaterial(forProperty("coverMaterial")) : null;
        this.dateCreated = _super.dateCreated;
        this.deleted = _super.deleted;
        this.id = _super.id;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

