package com.finance.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyTrends {
  
	 private LocalDate date;
	   private double amount;
   

}
