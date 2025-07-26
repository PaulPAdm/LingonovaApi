package io.github.paulpope.lingonova.library.entities.factories;

import io.github.paulpope.lingonova.library.dto.requests.Request;

import java.util.ArrayList;
import java.util.List;

public interface EntityFactory<R extends Request, E>
{
    E from(R request);
    default List<E> fromList(List<R> requests){
        List<E> entities = new ArrayList<>();
        for (R request : requests) {
            entities.add(from(request));
        }
        return entities;
    }
}
