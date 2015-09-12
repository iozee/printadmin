package ru.iozee.easprint.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.StringPath;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QClient is a Querydsl query type for Client
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QClient extends EntityPathBase<Client> {

    private static final long serialVersionUID = -1882031197L;

    public static final QClient client = new QClient("client");

    public final ru.iozee.common.model.QNamedCommonEntity _super = new ru.iozee.common.model.QNamedCommonEntity(this);

    public final StringPath email = createString("email");

    //inherited
    public final NumberPath<Integer> id = _super.id;

    public final StringPath mobileFirst = createString("mobileFirst");

    public final StringPath mobileSecond = createString("mobileSecond");

    //inherited
    public final StringPath name = _super.name;

    public final NumberPath<Integer> ordersCount = createNumber("ordersCount", Integer.class);

    public final StringPath phoneFirst = createString("phoneFirst");

    public final StringPath phoneSecond = createString("phoneSecond");

    public QClient(String variable) {
        super(Client.class, forVariable(variable));
    }

    public QClient(Path<? extends Client> path) {
        super(path.getType(), path.getMetadata());
    }

    public QClient(PathMetadata<?> metadata) {
        super(Client.class, metadata);
    }

}

