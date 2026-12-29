package com.exerciciosmodulo6.exercicio2.dto.req;

import org.springframework.http.HttpStatus;

public record ExceptionDTOReq(HttpStatus status, String message) {

}
