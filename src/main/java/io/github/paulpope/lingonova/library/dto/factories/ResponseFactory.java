package io.github.paulpope.lingonova.library.dto.factories;

import io.github.paulpope.lingonova.library.dto.responses.Response;

import java.util.List;

public interface ResponseFactory<R extends Response, E > {
     R from(E exercise);
     List<R> fromList(List<E> exercises);

}
