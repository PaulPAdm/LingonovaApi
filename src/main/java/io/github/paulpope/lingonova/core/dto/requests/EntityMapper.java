package io.github.paulpope.lingonova.core.dto.requests;

import java.util.ArrayList;
import java.util.List;

public interface EntityMapper<R extends Request, E> {
    E from(R request);

    default List<E> fromList(List<R> requests) {
        List<E> entities = new ArrayList<>();
        for (R request : requests) {
            entities.add(from(request));
        }
        return entities;
    }
}
