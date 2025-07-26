package io.github.paulpope.lingonova.library.dto.factories;

import io.github.paulpope.lingonova.library.dto.responses.Response;

import java.util.ArrayList;
import java.util.List;

public interface ResponseFactory<R extends Response, E > {
     R from(E exercise);

     default List<R> fromList(List<E> entities){
          List<R> responses = new ArrayList<>();
          for (E entity : entities) {
               responses.add(from(entity));
          }
          return responses;
     }
}
