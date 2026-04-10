package com.finance.finance_dashboard.Dashboard.dto;


import com.finance.finance_dashboard.FinancialRecord.entity.RecordType;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecentTransactionResponse {

    private double amount;
    private RecordType type;
    private String category;
    private LocalDate date;
}