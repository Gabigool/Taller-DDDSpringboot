package com.ecommerce.shared.application;

public interface UseCase<T, R> {
    R execute(T request);
}
