package com.ms.msbom.application.port.input;


import com.ms.msbom.application.ApplicationException;
import com.ms.msbom.infrastructurecross.application.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import reactor.core.publisher.Mono;

public interface IErrorHandlerController {

    Mono<ResponseEntity<ErrorResponse>> applicationException(ServerHttpRequest request, ApplicationException e);
}