package com.shruti.finance.controller;

import com.shruti.finance.entity.FinancialRecord;
import com.shruti.finance.entity.RecordType;
import com.shruti.finance.service.FinancialRecordService;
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

    // Create Record
    @PostMapping
    public FinancialRecord createRecord(@RequestBody FinancialRecord record) {
        return recordService.createRecord(record);
    }

    // Get All Records
    @GetMapping
    public List<FinancialRecord> getAllRecords() {
        return recordService.getAllRecords();
    }

    // Update Record
    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id, @RequestBody FinancialRecord record) {
        return recordService.updateRecord(id, record);
    }

    // Delete Record
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return "Record deleted successfully";
    }

    // 🔍 FILTER APIs

    // By Type
    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable RecordType type) {
        return recordService.getByType(type);
    }

    // By Category
    @GetMapping("/category/{category}")
    public List<FinancialRecord> getByCategory(@PathVariable String category) {
        return recordService.getByCategory(category);
    }

    // By Date Range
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