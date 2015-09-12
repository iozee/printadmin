package ru.iozee.easprint.model;

import com.mysema.query.types.Path;
import com.mysema.query.types.PathMetadata;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.StringPath;

import javax.annotation.Generated;

import static com.mysema.query.types.PathMetadataFactory.forVariable;


/**
 * QLamination is a Querydsl query type for Lamination
 */
@Generated("com.mysema.query.codegen.EntitySerializer")
public class QLamination extends EntityPathBase<Lamination> {

    private static final long serialVersionUID = -821928912L;

    public static final QLamination lamination = new QLamination("lamination");

    public final ru.iozee.common.model.QNamedCommonEntity _super = new ru.iozee.common.model.QNamedCommonEntity(this);

    //inherited
    public final NumberPath<Integer> id = _super.id;

    //inherited
    public final StringPath name = _super.name;

    public QLamination(String variable) {
        super(Lamination.class, forVariable(variable));
    }

    public QLamination(Path<? extends Lamination> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLamination(PathMetadata<?> metadata) {
        super(Lamination.class, metadata);
    }

}

