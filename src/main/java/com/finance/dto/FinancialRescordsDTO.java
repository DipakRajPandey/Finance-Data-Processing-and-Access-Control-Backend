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
	private String type;
	private String category;
	private String note;
	
	
}
