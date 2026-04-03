package io.zorvyn.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.zorvyn.entity.RecordType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateFinancialRecordRequest {
	
	@DecimalMin(value = "0.01" , message = "Ammount must be greater than 0")
	private BigDecimal amount;
	
	private RecordType type;
	
	@Size(max =50 , message = "Category must not exceed 50 characters" )
	private String category;

	@PastOrPresent(message = "Data cannot be in the future")
	private LocalDate date;
	
	@Size(max=255 , message = "Notes cannot exceed 255 characters ")
	private String notes;
}
