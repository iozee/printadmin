package ru.iozee.easprint.querydsl.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.BooleanPath;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import ru.iozee.easprint.model.OrderPrintWork;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QOrderPrintWork is a Querydsl query type for OrderPrintWork
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QOrderPrintWork extends EntityPathBase<OrderPrintWork> {

    private static final long serialVersionUID = -1674252408L;

    public static final QOrderPrintWork orderPrintWork = new QOrderPrintWork("orderPrintWork");

    public final QCommonEntity _super = new QCommonEntity(this);

    public final BooleanPath bw = createBoolean("bw");

    public final BooleanPath c = createBoolean("c");

    //inherited
    public final NumberPath<Integer> id = _super.id;

    public final BooleanPath isFullColor = createBoolean("isFullColor");

    public final BooleanPath k = createBoolean("k");

    public final BooleanPath m = createBoolean("m");

    public final BooleanPath noPrint = createBoolean("noPrint");

    public final BooleanPath y = createBoolean("y");

    public QOrderPrintWork(String variable) {
        super(OrderPrintWork.class, forVariable(variable));
    }

    public QOrderPrintWork(Path<? extends OrderPrintWork> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOrderPrintWork(PathMetadata<?> metadata) {
        super(OrderPrintWork.class, metadata);
    }

}

