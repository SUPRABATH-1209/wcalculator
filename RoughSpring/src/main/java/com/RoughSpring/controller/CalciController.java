package com.RoughSpring.controller;

import com.RoughSpring.dto.requestDTO.CalciRequestDTO;
import com.RoughSpring.dto.responseDTO.CalciResponseDTO;
import com.RoughSpring.service.Operations;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class CalciController {

    private final Operations operations;

    public CalciController(Operations operations) {
        this.operations = operations;
    }

    @PostMapping("/add")
    public CalciResponseDTO add(@RequestBody CalciRequestDTO calciRequestDTO) {
        double res = operations.add(calciRequestDTO.getA(), calciRequestDTO.getB());
        return new CalciResponseDTO("ADD", res, "SUCCESS", LocalDateTime.now());
    }

    @PostMapping("/sub")
    public CalciResponseDTO sub(@RequestBody CalciRequestDTO calciRequestDTO) {
        double res = operations.sub(calciRequestDTO.getA(), calciRequestDTO.getB());
        return new CalciResponseDTO("SUB", res, "SUCCESS", LocalDateTime.now());
    }

    @PostMapping("/mul")
    public CalciResponseDTO mul(@RequestBody CalciRequestDTO calciRequestDTO) {
        double res = operations.mul(calciRequestDTO.getA(), calciRequestDTO.getB());
        return new CalciResponseDTO("MUL", res, "SUCCESS", LocalDateTime.now());
    }
    @PostMapping("/div")
    public CalciResponseDTO div(@RequestBody CalciRequestDTO calciRequestDTO) {
        double res;
        try {
            res = operations.div(calciRequestDTO.getA(), calciRequestDTO.getB());
            return new CalciResponseDTO("DIV", res, "SUCCESS", LocalDateTime.now());
        } catch (ArithmeticException e) {
            return new CalciResponseDTO("DIV", 0, "FAILED: Division by zero", LocalDateTime.now());
        }
    }

}
