package io.zorvyn.dto.response;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardSummaryResponse {
	
	private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netBalance;
    private long totalRecords;
    private Map<String, BigDecimal> categoryWiseTotals;
    private List<FinancialRecordResponse> recentActivity;
}
