package io.zorvyn.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import io.zorvyn.entity.FinancialRecord;
import io.zorvyn.entity.RecordType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class FinancialRecordResponse {
	
	private Long id;
	private BigDecimal amount;
	private RecordType type;
	private String category;
	private LocalDate date;
	private String notes;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	
	public static FinancialRecordResponse toResponse(FinancialRecord record) {
        if (record == null) return null;
        FinancialRecordResponse res = new FinancialRecordResponse();
        res.setId(record.getId());
        res.setAmount(record.getAmount());
        res.setType(record.getType());
        res.setCategory(record.getCategory());
        res.setDate(record.getDate());
        res.setNotes(record.getNotes());
        res.setCreatedAt(record.getCreatedAt());
        res.setUpdatedAt(record.getUpdatedAt());
        return res;
    }

    // List mapping for multiple records
    public static List<FinancialRecordResponse> toResponseList(List<FinancialRecord> records) {
        if (records == null || records.isEmpty()) return Collections.emptyList();
        return records.stream()
                .map(FinancialRecordResponse::toResponse)
                .collect(Collectors.toList());
    }
	
	

}
