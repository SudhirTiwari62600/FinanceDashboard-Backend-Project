package com.finance.finance_dashboard.FinancialRecord.service;


import com.finance.finance_dashboard.FinancialRecord.dto.FinancialRecordRequest;
import com.finance.finance_dashboard.FinancialRecord.entity.FinancialRecord;
import com.finance.finance_dashboard.FinancialRecord.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FinancialRecordServiceImpl implements FinancialRecordService {

    private final FinancialRecordRepository repository;

    @Override
    public FinancialRecord createRecord(FinancialRecordRequest request) {

        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(request.getType())
                .category(request.getCategory())
                .date(request.getDate())
                .notes(request.getNotes())
                .build();

        return repository.save(record);
    }

    @Override
    public List<FinancialRecord> getAllRecords() {
        return repository.findAll();
    }

    @Override
    public FinancialRecord updateRecord(Long id, FinancialRecordRequest request) {

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());

        return repository.save(record);
    }

    @Override
    public void deleteRecord(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<FinancialRecord> getRecordsByCategory(String category) {
        return repository.findByCategory(category);
    }

    @Override
    public List<FinancialRecord> getRecordsByDate(LocalDate date) {
        return repository.findByDate(date);
    }
}