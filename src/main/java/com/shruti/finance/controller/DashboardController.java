package com.shruti.finance.controller;

import com.shruti.finance.dto.DashboardSummaryDTO;
import com.shruti.finance.service.FinancialRecordService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final FinancialRecordService recordService;

    public DashboardController(FinancialRecordService recordService) {
        this.recordService = recordService;
    }

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {
        return recordService.getDashboardSummary();
    }
}