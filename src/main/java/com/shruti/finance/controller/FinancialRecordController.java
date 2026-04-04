package com.shruti.finance.controller;

import com.shruti.finance.entity.FinancialRecord;
import com.shruti.finance.entity.RecordType;
import com.shruti.finance.service.FinancialRecordService;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService recordService;

    public FinancialRecordController(FinancialRecordService recordService) {
        this.recordService = recordService;
    }

    // CREATE → ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public FinancialRecord createRecord(@Valid @RequestBody FinancialRecord record) {
        return recordService.createRecord(record);
    }

    // GET → ALL roles
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping
    public List<FinancialRecord> getAllRecords() {
        return recordService.getAllRecords();
    }

    // UPDATE → ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id, @RequestBody FinancialRecord record) {
        return recordService.updateRecord(id, record);
    }

    // DELETE → ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return "Record deleted successfully";
    }

    
    // FILTERS

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable RecordType type) {
        return recordService.getByType(type);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping("/category/{category}")
    public List<FinancialRecord> getByCategory(@PathVariable String category) {
        return recordService.getByCategory(category);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping("/date")
    public List<FinancialRecord> getByDateRange(
            @RequestParam String start,
            @RequestParam String end
    ) {
        return recordService.getByDateRange(
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }
}