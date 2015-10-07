package ru.iozee.easprint.model.orders;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QOrderVisitingCard is a Querydsl query type for OrderVisitingCard
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QOrderVisitingCard extends EntityPathBase<OrderVisitingCard> {

    private static final long serialVersionUID = -568612956L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderVisitingCard orderVisitingCard = new QOrderVisitingCard("orderVisitingCard");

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

    public final ru.iozee.easprint.model.QOrderLaminationWork lamination;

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

    public QOrderVisitingCard(String variable) {
        this(OrderVisitingCard.class, forVariable(variable), INITS);
    }

    public QOrderVisitingCard(Path<? extends OrderVisitingCard> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderVisitingCard(PathMetadata metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderVisitingCard(PathMetadata metadata, PathInits inits) {
        this(OrderVisitingCard.class, metadata, inits);
    }

    public QOrderVisitingCard(Class<? extends OrderVisitingCard> type, PathMetadata metadata, PathInits inits) {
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
        this.lamination = inits.isInitialized("lamination") ? new ru.iozee.easprint.model.QOrderLaminationWork(forProperty("lamination"), inits.get("lamination")) : null;
        this.material = inits.isInitialized("material") ? new ru.iozee.easprint.model.QMaterial(forProperty("material")) : null;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

