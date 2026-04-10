package com.finance.finance_dashboard.FinancialRecord.dto;


import com.finance.finance_dashboard.FinancialRecord.entity.RecordType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class FinancialRecordRequest {

    private double amount;
    private RecordType type;
    private String category;
    private LocalDate date;
    private String notes;

}