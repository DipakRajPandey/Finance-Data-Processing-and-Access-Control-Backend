package com.finance.dto;

import java.time.LocalDate;

import com.finance.entity.Role;
import com.finance.entity.Type;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FinancialRescordsDTO {
	private double amount;
	
	@Enumerated(EnumType.STRING)
	private Type type;
	private String category;
	private LocalDate date;
	private String note;
	
	
}
