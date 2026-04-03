package io.zorvyn.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import io.zorvyn.entity.FinancialRecord;
import io.zorvyn.entity.RecordType;
import io.zorvyn.entity.User;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByUserAndDeletedFalse(User user);

    List<FinancialRecord> findByUserAndTypeAndDeletedFalse(User user, RecordType type);

    List<FinancialRecord> findByUserAndCategoryAndDeletedFalse(User user, String category);

    List<FinancialRecord> findByUserAndDateBetweenAndDeletedFalse(
            User user, LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinancialRecord f " +
           "WHERE f.user = :user AND f.type = 'INCOME' AND f.deleted = false")
    BigDecimal getTotalIncome(@Param("user") User user);

    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinancialRecord f " +
           "WHERE f.user = :user AND f.type = 'EXPENSE' AND f.deleted = false")
    BigDecimal getTotalExpense(@Param("user") User user);

    @Query("SELECT f.category, SUM(f.amount) FROM FinancialRecord f " +
           "WHERE f.user = :user AND f.deleted = false GROUP BY f.category")
    List<Object[]> getCategoryWiseTotals(@Param("user") User user);

    @Query("SELECT MONTH(f.date), YEAR(f.date), f.type, SUM(f.amount) " +
           "FROM FinancialRecord f " +
           "WHERE f.user = :user AND f.deleted = false " +
           "GROUP BY YEAR(f.date), MONTH(f.date), f.type " +
           "ORDER BY YEAR(f.date), MONTH(f.date)")
    List<Object[]> getMonthlyTrends(@Param("user") User user);

    List<FinancialRecord> findTop10ByUserAndDeletedFalseOrderByCreatedAtDesc(User user);
}