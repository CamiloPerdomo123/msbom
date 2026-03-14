package com.ms.msbom.infrastructure;

import com.ms.msbom.application.ApplicationException;
import com.ms.msbom.application.port.interactor.ILogging;
import com.ms.msbom.infrastructure.controller.ErrorHandlerController;
import com.ms.msbom.infrastructurecross.application.ErrorResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.RequestPath;
import org.springframework.http.server.reactive.ServerHttpRequest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ErrorHandlerControllerTest {

    @Mock
    private ILogging logging;

    @Mock
    private ServerHttpRequest request;

    @Mock
    private RequestPath path;

    @InjectMocks
    private ErrorHandlerController errorHandlerController;

    @BeforeEach
    void setUp() {
        when(request.getPath()).thenReturn(path);
        when(path.toString()).thenReturn("/products/1/materials");
    }

    @Test
    void applicationException_shouldReturnErrorResponse() {

        ApplicationException exception =
                new ApplicationException(
                        "Application error",
                        "500-01",
                        HttpStatus.INTERNAL_SERVER_ERROR
                );

        Mono<ResponseEntity<ErrorResponse>> result =
                errorHandlerController.applicationException(request, exception);

        StepVerifier.create(result)
                .assertNext(response -> {

                    assert response.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR;
                    assert response.getBody() != null;
                    assert response.getBody().getError().getCode()
                            .equals("500-01");

                })
                .verifyComplete();

        verify(logging).error(
                contains("ERROR"),
                eq(exception),
                eq("500-01"),
                eq("/products/1/materials"),
                eq("Application error")
        );
    }
}
