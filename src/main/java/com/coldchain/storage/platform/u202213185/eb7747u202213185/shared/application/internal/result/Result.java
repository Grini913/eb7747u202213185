package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.application.internal.result;

public sealed interface Result<T> permits Result.Success, Result.Failure {

    default boolean isSuccess() {
        return this instanceof Success<T>;
    }

    record Success<T>(T value) implements Result<T> {
    }


    record Failure<T>(Error error) implements Result<T> {
    }

    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    static <T> Result<T> failure(Error error) {
        return new Failure<>(error);
    }
}