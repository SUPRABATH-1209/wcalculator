package com.RoughSpring.dto.responseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class CalciResponseDTO {
    private String operation;
    private double result;
    private String status;
    private LocalDateTime timestamp;

    public CalciResponseDTO(String operation, double result, String status, LocalDateTime timestamp) {
        this.operation = operation;
        this.result = result;
        this.status = status;
        this.timestamp = timestamp;

    }
    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
