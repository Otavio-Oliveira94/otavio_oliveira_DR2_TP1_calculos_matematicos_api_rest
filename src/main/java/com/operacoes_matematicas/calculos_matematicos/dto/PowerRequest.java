package com.operacoes_matematicas.calculos_matematicos.dto;

import java.math.BigDecimal;

public class PowerRequest {
    private BigDecimal a;
    private Integer exponent;

    public BigDecimal getA() {
        return a;
    }

    public void setA(BigDecimal a) {
        this.a = a;
    }

    public Integer getExponent() {
        return exponent;
    }

    public void setExponent(Integer exponent) {
        this.exponent = exponent;
    }
}
