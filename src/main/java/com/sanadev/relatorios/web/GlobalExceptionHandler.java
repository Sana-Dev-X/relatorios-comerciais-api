package com.sanadev.relatorios.web;
import com.sanadev.relatorios.service.RegraNegocioException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RegraNegocioException.class) ProblemDetail business(RegraNegocioException ex) { return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage()); }
}
