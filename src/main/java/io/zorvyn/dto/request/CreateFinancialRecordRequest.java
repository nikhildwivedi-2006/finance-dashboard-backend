package io.zorvyn.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.zorvyn.entity.RecordType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateFinancialRecordRequest {
	
	@NotNull(message = "Amount is required ")
	@DecimalMin(value = "0.01" , message = "Amount must be greater than 0")
	private BigDecimal amount;
	
	@NotNull(message= "Type is required")
	private RecordType type;
	
	@NotBlank(message = "category is required")
	@Size(max=50 , message = "category must not exceed 50 characters")
	private String category;
	
	@NotNull(message = "Date is required")
	@PastOrPresent(message = "Date cannot be in the future")
	private LocalDate date;
	
	@Size(max = 255 , message = "Notes cannot exceed 255 characters")
	private String notes;
}
