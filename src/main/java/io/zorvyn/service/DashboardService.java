
package io.zorvyn.service;

import io.zorvyn.dto.response.DashboardSummaryResponse;
import io.zorvyn.dto.response.FinancialRecordResponse;
import io.zorvyn.entity.User;
import io.zorvyn.exception.ResourceNotFoundException;
import io.zorvyn.repository.FinancialRecordRepository;
import io.zorvyn.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public DashboardSummaryResponse getSummary(String email) {
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        BigDecimal totalIncome = recordRepository.getTotalIncome(user);
        BigDecimal totalExpense = recordRepository.getTotalExpense(user);
        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpense == null) totalExpense = BigDecimal.ZERO;
        BigDecimal netBalance = totalIncome.subtract(totalExpense);

        // category wise totals
        List<Object[]> categoryData = recordRepository.getCategoryWiseTotals(user);
        Map<String, BigDecimal> categoryWiseTotals = new LinkedHashMap<>();
        for (Object[] row : categoryData) {
            categoryWiseTotals.put((String) row[0], (BigDecimal) row[1]);
        }

        // recent activity
        List<FinancialRecordResponse> recentActivity = FinancialRecordResponse.toResponseList(
                recordRepository.findTop10ByUserAndDeletedFalseOrderByCreatedAtDesc(user));

        // total records
        long totalRecords = recordRepository.findByUserAndDeletedFalse(user).size();

        return DashboardSummaryResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .netBalance(netBalance)
                .categoryWiseTotals(categoryWiseTotals)
                .recentActivity(recentActivity)
                .totalRecords(totalRecords)
                .build();
    }
}
