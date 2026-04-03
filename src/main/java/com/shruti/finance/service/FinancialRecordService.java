package com.shruti.finance.service;

import com.shruti.finance.dto.DashboardSummaryDTO;
import com.shruti.finance.entity.FinancialRecord;
import com.shruti.finance.entity.RecordType;
import com.shruti.finance.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;

    public FinancialRecordService(FinancialRecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    // CREATE
    public FinancialRecord createRecord(FinancialRecord record) {
        return recordRepository.save(record);
    }

    // READ ALL
    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }

    // UPDATE
    public FinancialRecord updateRecord(Long id, FinancialRecord updated) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(updated.getAmount());
        record.setType(updated.getType());
        record.setCategory(updated.getCategory());
        record.setDate(updated.getDate());
        record.setDescription(updated.getDescription());

        return recordRepository.save(record);
    }

    // DELETE
    public void deleteRecord(Long id) {
        recordRepository.deleteById(id);
    }

    // FILTERING
    public List<FinancialRecord> getByType(RecordType type) {
        return recordRepository.findByType(type);
    }

    public List<FinancialRecord> getByCategory(String category) {
        return recordRepository.findByCategory(category);
    }

    public List<FinancialRecord> getByDateRange(LocalDate start, LocalDate end) {
        return recordRepository.findByDateBetween(start, end);
    }
    public DashboardSummaryDTO getDashboardSummary() {

    List<FinancialRecord> records = recordRepository.findAll();

    double totalIncome = 0;
    double totalExpense = 0;

    Map<String, Double> categoryMap = new HashMap<>();

    for (FinancialRecord record : records) {

        if (record.getType() == RecordType.INCOME) {
            totalIncome += record.getAmount();
        } else {
            totalExpense += record.getAmount();
        }

        categoryMap.put(
                record.getCategory(),
                categoryMap.getOrDefault(record.getCategory(), 0.0) + record.getAmount()
        );
    }

    return new DashboardSummaryDTO(
            totalIncome,
            totalExpense,
            totalIncome - totalExpense,
            categoryMap
    );
}
}