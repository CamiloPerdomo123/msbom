package com.ms.msbom.application.port.interactor;

public interface ILogging {

    void info(String message, Object... params);

    void error(String message, Throwable ex, Object... params);
}