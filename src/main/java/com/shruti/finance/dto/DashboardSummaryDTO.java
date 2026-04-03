package com.shruti.finance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class DashboardSummaryDTO {

    private double totalIncome;
    private double totalExpense;
    private double netBalance;
    private Map<String, Double> categoryWise;
}