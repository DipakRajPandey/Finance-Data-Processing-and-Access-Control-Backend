package com.finance.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumeratedValue;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="FinancialRecords")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecords {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Min(value=0 ,message="Amount must be Positive")
	private double amount;
	
	@Enumerated(EnumType.STRING)
	private Type type;
	
	@NotBlank(message="Category of Income/Expense is required ")
	private String category;
	@DateTimeFormat(iso=ISO.DATE)
	private LocalDate date;
	private String note;
	@ManyToOne
	private Users createdBy;
	
	
}
