package com.finance.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
	private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;
    
     private List<CategoryDTO> categoryTotals;
	private List<MonthlyTrends> monthlyTrends;
}
