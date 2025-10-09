package io.github.paulpope.lingonova.core.mappers;

import java.util.ArrayList;
import java.util.List;

public interface CommandMapper<R, E> {
    E from(R request);

    default List<E> fromList(List<R> requests) {
        List<E> entities = new ArrayList<>();
        for (R request : requests) {
            entities.add(from(request));
        }
        return entities;
    }
}
