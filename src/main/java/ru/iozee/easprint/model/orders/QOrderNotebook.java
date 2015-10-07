package ru.iozee.easprint.model.orders;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QOrderNotebook is a Querydsl query type for OrderNotebook
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QOrderNotebook extends EntityPathBase<OrderNotebook> {

    private static final long serialVersionUID = -1564315240L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOrderNotebook orderNotebook = new QOrderNotebook("orderNotebook");

    public final ru.iozee.easprint.model.QOrderItem _super;

    //inherited
    public final NumberPath<Integer> amount;

    public final ru.iozee.easprint.model.QMaterial blockMaterial;

    //inherited
    public final StringPath comment;

    //inherited
    public final NumberPath<java.math.BigDecimal> cost;

    public final ru.iozee.easprint.model.QOrderPrintWork coverBackBackPrint;

    public final ru.iozee.easprint.model.QOrderPrintWork coverBackFacePrint;

    public final ru.iozee.easprint.model.QLamination coverBackLamination;

    public final ru.iozee.easprint.model.QMaterial coverBackMaterial;

    public final ru.iozee.easprint.model.QOrderPrintWork coverBackPrint;

    public final ru.iozee.easprint.model.QOrderPrintWork coverFacePrint;

    public final ru.iozee.easprint.model.QLamination coverLamination;

    public final ru.iozee.easprint.model.QMaterial coverMaterial;

    //inherited
    public final DateTimePath<java.util.Date> dateCreated;

    //inherited
    public final BooleanPath deleted;

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    //inherited
    public final NumberPath<Integer> id;

    // inherited
    public final ru.iozee.easprint.model.QOrder order;

    public final NumberPath<Integer> pageCount = createNumber("pageCount", Integer.class);

    // inherited
    public final ru.iozee.easprint.model.QService service;

    // inherited
    public final ru.iozee.easprint.model.QOrderItemStatus status;

    //inherited
    public final DateTimePath<java.util.Date> timeCreated;

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QOrderNotebook(String variable) {
        this(OrderNotebook.class, forVariable(variable), INITS);
    }

    public QOrderNotebook(Path<? extends OrderNotebook> path) {
        this(path.getType(), path.getMetadata(), path.getMetadata().isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderNotebook(PathMetadata metadata) {
        this(metadata, metadata.isRoot() ? INITS : PathInits.DEFAULT);
    }

    public QOrderNotebook(PathMetadata metadata, PathInits inits) {
        this(OrderNotebook.class, metadata, inits);
    }

    public QOrderNotebook(Class<? extends OrderNotebook> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new ru.iozee.easprint.model.QOrderItem(type, metadata, inits);
        this.amount = _super.amount;
        this.blockMaterial = inits.isInitialized("blockMaterial") ? new ru.iozee.easprint.model.QMaterial(forProperty("blockMaterial")) : null;
        this.comment = _super.comment;
        this.cost = _super.cost;
        this.coverBackBackPrint = inits.isInitialized("coverBackBackPrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("coverBackBackPrint")) : null;
        this.coverBackFacePrint = inits.isInitialized("coverBackFacePrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("coverBackFacePrint")) : null;
        this.coverBackLamination = inits.isInitialized("coverBackLamination") ? new ru.iozee.easprint.model.QLamination(forProperty("coverBackLamination")) : null;
        this.coverBackMaterial = inits.isInitialized("coverBackMaterial") ? new ru.iozee.easprint.model.QMaterial(forProperty("coverBackMaterial")) : null;
        this.coverBackPrint = inits.isInitialized("coverBackPrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("coverBackPrint")) : null;
        this.coverFacePrint = inits.isInitialized("coverFacePrint") ? new ru.iozee.easprint.model.QOrderPrintWork(forProperty("coverFacePrint")) : null;
        this.coverLamination = inits.isInitialized("coverLamination") ? new ru.iozee.easprint.model.QLamination(forProperty("coverLamination")) : null;
        this.coverMaterial = inits.isInitialized("coverMaterial") ? new ru.iozee.easprint.model.QMaterial(forProperty("coverMaterial")) : null;
        this.dateCreated = _super.dateCreated;
        this.deleted = _super.deleted;
        this.id = _super.id;
        this.order = _super.order;
        this.service = _super.service;
        this.status = _super.status;
        this.timeCreated = _super.timeCreated;
    }

}

