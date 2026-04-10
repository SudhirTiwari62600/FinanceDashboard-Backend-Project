package com.finance.finance_dashboard.FinancialRecord.service;


import com.finance.finance_dashboard.FinancialRecord.dto.FinancialRecordRequest;
import com.finance.finance_dashboard.FinancialRecord.entity.FinancialRecord;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordService {

    FinancialRecord createRecord(FinancialRecordRequest request);

    List<FinancialRecord> getAllRecords();

    FinancialRecord updateRecord(Long id, FinancialRecordRequest request);

    void deleteRecord(Long id);

    List<FinancialRecord> getRecordsByCategory(String category);

    List<FinancialRecord> getRecordsByDate(LocalDate date);

}