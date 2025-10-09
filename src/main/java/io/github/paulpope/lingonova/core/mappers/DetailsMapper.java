package io.github.paulpope.lingonova.core.mappers;

import io.github.paulpope.lingonova.core.dto.Dto;

import java.util.ArrayList;
import java.util.List;

public interface DetailsMapper<R extends Dto, E > {
     R toDetails(E entity);

     default List<R> fromListToDetails(List<E> entities){
          List<R> responses = new ArrayList<>();
          for (E entity : entities) {
               responses.add(toDetails(entity));
          }
          return responses;
     }
}
