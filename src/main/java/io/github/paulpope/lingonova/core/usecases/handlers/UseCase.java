package io.github.paulpope.lingonova.core.usecases.handlers;

@FunctionalInterface
public interface UseCase <I, O>{
    O handle(I input);
}
