package com.operacoes_matematicas.calculos_matematicos.controller;

import com.operacoes_matematicas.calculos_matematicos.dto.OperationResponse;
import com.operacoes_matematicas.calculos_matematicos.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class CalculatorController {
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    //GET e POST para adição
    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public OperationResponse add(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b){

        BigDecimal result = calculatorService.add(a,b);

        return new OperationResponse("add", result);
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public OperationResponse subtract(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b){

        BigDecimal result = calculatorService.subtract(a,b);

        return new OperationResponse("subtract", result);
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public OperationResponse multiply(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b){

        BigDecimal result = calculatorService.multiply(a,b);

        return new OperationResponse("multiply", result);
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public OperationResponse divide(
            @RequestParam BigDecimal a,
            @RequestParam BigDecimal b){

        BigDecimal result = calculatorService.divide(a,b);

        return new OperationResponse("divide", result);
    }

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public OperationResponse power(
            @RequestParam BigDecimal a,
            @RequestParam Integer exponent){

        BigDecimal result = calculatorService.power(a,exponent);

        return new OperationResponse("power", result);
    }
}
