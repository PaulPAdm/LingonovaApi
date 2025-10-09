package io.github.paulpope.lingonova.core.mappers;

import io.github.paulpope.lingonova.core.dto.Dto;

import java.util.ArrayList;
import java.util.List;

public interface SummaryMapper<R extends Dto, E > {
    R toSummary(E entity);

    default List<R> fromListToSummaries(List<E> entities){
        List<R> responses = new ArrayList<>();
        for (E entity : entities) {
            responses.add(toSummary(entity));
        }
        return responses;
    }
}