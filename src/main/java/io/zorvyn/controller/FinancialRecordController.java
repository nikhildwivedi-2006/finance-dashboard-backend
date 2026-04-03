package io.zorvyn.controller;

import io.zorvyn.dto.request.CreateFinancialRecordRequest;
import io.zorvyn.dto.request.UpdateFinancialRecordRequest;
import io.zorvyn.dto.response.FinancialRecordResponse;
import io.zorvyn.entity.RecordType;
import io.zorvyn.service.FinancialRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class FinancialRecordController {

    private final FinancialRecordService recordService;

    /**
     * Creates a new financial record for the logged in user.
     * Only Admin and Analyst can create records.
     * Returns 201 Created with the new record details.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<FinancialRecordResponse> createRecord(
            @Valid @RequestBody CreateFinancialRecordRequest request,
            Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(recordService.createRecord(request, authentication.getName()));
    }

    /**
     * Returns all active records of the logged in user.
     * All authenticated users can access this endpoint.
     */
    @GetMapping
    public ResponseEntity<List<FinancialRecordResponse>> getAllRecords(Authentication authentication) {
        return ResponseEntity.ok(recordService.getAllRecords(authentication.getName()));
    }

    /**
     * Returns a single record by its ID.
     * Returns 404 if record not found.
     * Returns 403 if record belongs to another user.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FinancialRecordResponse> getRecordById(
            @PathVariable Long id,
            Authentication authentication) {
        return ResponseEntity.ok(recordService.getRecordById(id, authentication.getName()));
    }

    
    /**
     * Updates an existing record.
     * Only Admin and Analyst can update records.
     * Only the fields provided in the request will be updated.
     * Returns 404 if record not found.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<FinancialRecordResponse> updateRecord(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFinancialRecordRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(recordService.updateRecord(id, request, authentication.getName()));
    }

    /**
     * Soft deletes a record — record is not permanently removed.
     * Only Admin can delete records.
     * Returns 204 No Content on success.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteRecord(
            @PathVariable Long id,
            Authentication authentication) {
        recordService.deleteRecord(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }

    /**
     * Returns all records filtered by type — INCOME or EXPENSE.
     * All authenticated users can access this endpoint.
     */
    @GetMapping("/filter/type")
    public ResponseEntity<List<FinancialRecordResponse>> getRecordsByType(
            @RequestParam RecordType type,
            Authentication authentication) {
        return ResponseEntity.ok(recordService.getRecordsByType(type, authentication.getName()));
    }

    /**
     * Returns all records filtered by category.
     * All authenticated users can access this endpoint.
     */
    @GetMapping("/filter/category")
    public ResponseEntity<List<FinancialRecordResponse>> getRecordsByCategory(
            @RequestParam String category,
            Authentication authentication) {
        return ResponseEntity.ok(recordService.getRecordsByCategory(category, authentication.getName()));
    }

    /**
     * Returns all records within a specific date range.
     * All authenticated users can access this endpoint.
     */
    @GetMapping("/filter/date")
    public ResponseEntity<List<FinancialRecordResponse>> getRecordsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            Authentication authentication) {
        return ResponseEntity.ok(recordService.getRecordsByDateRange(start, end, authentication.getName()));
    }
}