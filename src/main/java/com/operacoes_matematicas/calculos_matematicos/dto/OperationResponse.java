package com.operacoes_matematicas.calculos_matematicos.dto;

import java.math.BigDecimal;

public class OperationResponse {
    private String operation;
    private BigDecimal result;

    public OperationResponse(String operation, BigDecimal result) {
        this.operation = operation;
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public BigDecimal getResult() {
        return result;
    }
}