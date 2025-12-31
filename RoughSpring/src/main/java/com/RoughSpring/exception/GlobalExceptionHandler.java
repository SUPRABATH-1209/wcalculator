//package com.RoughSpring.exception;
//
//import com.RoughSpring.dto.responseDTO.CalciResponseDTO;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseStatus;
//
//import java.time.LocalDateTime;
//
//@ControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(ArithmeticException.class)
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    public CalciResponseDTO handleArithmeticException(ArithmeticException ex) {
//        return new CalciResponseDTO(
//                "DIV",
//                0,
//                "FAILED: Division by zero is not allowed",
//                LocalDateTime.now()
//        );
//    }
//
//    @ExceptionHandler(Exception.class)
//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    public CalciResponseDTO handleGenericException(Exception ex) {
//        return new CalciResponseDTO(
//                "UNKNOWN",
//                0,
//                "FAILED: " + ex.getMessage(),
//                LocalDateTime.now()
//        );
//    }
//}
