package ru.iozee.easprint.querydsl.model.orders;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.*;
import ru.iozee.easprint.model.orders.OrderVisitingCard;
import ru.iozee.easprint.querydsl.model.*;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderVisitingCard is a Querydsl query type for OrderVisitingCard
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderVisitingCard extends EntityPathBase<OrderVisitingCard> {

    private static final long serialVersionUID = -568612956L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderVisitingCard orderVisitingCard = new QOrderVisitingCard("orderVisitingCard");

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

    public final QOrderLaminationWork lamination;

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

    public QOrderVisitingCard(String variable) {
        this(OrderVisitingCard.class, forVariable(variable), INITS);
    }

    public QOrderVisitingCard(Path<? extends OrderVisitingCard> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderVisitingCard(PathMetadata<?> metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderVisitingCard(PathMetadata<?> metadata, PathInits inits) {
        this(OrderVisitingCard.class, metadata, inits);
    }

    public QOrderVisitingCard(Class<? extends OrderVisitingCard> type, PathMetadata<?> metadata, PathInits inits) {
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
        this.lamination = inits.isInitialized("lamination") ? new QOrderLaminationWork(forProperty("lamination"), inits.get("lamination")) : null;
        this.material = inits.isInitialized("material") ? new QMaterial(forProperty("material")) : null;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

