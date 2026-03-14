package com.ms.msbom.infrastructure.controller;

import com.ms.msbom.application.ApplicationException;
import com.ms.msbom.application.port.input.IErrorHandlerController;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.infrastructurecross.application.ErrorInfo;
import com.ms.msbom.infrastructurecross.application.ErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@RestControllerAdvice
public class ErrorHandlerController implements IErrorHandlerController {

    private final ILogging log;

    private Mono<ResponseEntity<ErrorResponse>> buildErrorResponse(
            HttpStatus status,
            String message,
            String code,
            String uri,
            Exception e) {

        ErrorInfo errorInfo = new ErrorInfo(
                status.value(),
                message,
                code,
                uri
        );

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(errorInfo);

        log.error(
                "ERROR | Method: buildErrorResponse | Code: {} | Endpoint: {} | Message: {}",
                e,
                code,
                uri,
                message
        );

        return Mono.just(ResponseEntity.status(status).body(errorResponse));
    }

    @Override
    @ExceptionHandler(ApplicationException.class)
    public Mono<ResponseEntity<ErrorResponse>> applicationException(ServerHttpRequest request, ApplicationException e) {

        return buildErrorResponse(
                e.getHttpStatus(),
                e.getMessage(),
                e.getCodigoError(),
                request.getPath().toString(),
                e
        );
    }
}