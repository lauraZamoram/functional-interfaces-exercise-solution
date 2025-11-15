package edu.epam.fop.lambdas;

import java.util.function.Function;

@FunctionalInterface
public interface TriFunction<A,T,U, R> {
    R apply(A a, T t, U u);
}


