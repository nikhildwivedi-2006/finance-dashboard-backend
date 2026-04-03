package io.zorvyn.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import io.zorvyn.dto.request.CreateFinancialRecordRequest;
import io.zorvyn.dto.request.UpdateFinancialRecordRequest;
import io.zorvyn.dto.response.FinancialRecordResponse;
import io.zorvyn.entity.FinancialRecord;
import io.zorvyn.entity.RecordType;
import io.zorvyn.entity.User;
import io.zorvyn.exception.ResourceNotFoundException;
import io.zorvyn.exception.UnauthorizedException;
import io.zorvyn.repository.FinancialRecordRepository;
import io.zorvyn.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {
	
	 private final FinancialRecordRepository recordRepository;
	    private final UserRepository userRepository;

	    // Create record
	    public FinancialRecordResponse createRecord(CreateFinancialRecordRequest request, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	        FinancialRecord record = FinancialRecord.builder()
	                .amount(request.getAmount())
	                .type(request.getType())
	                .category(request.getCategory())
	                .date(request.getDate())
	                .notes(request.getNotes())
	                .deleted(false)
	                .user(user)
	                .build();

	        return FinancialRecordResponse.toResponse(recordRepository.save(record));
	    }

	    // Get all records of user
	    public List<FinancialRecordResponse> getAllRecords(String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        return FinancialRecordResponse.toResponseList(
	                recordRepository.findByUserAndDeletedFalse(user));
	    }

	    // Get record by id
	    public FinancialRecordResponse getRecordById(Long id, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        FinancialRecord record = recordRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
	        if (!record.getUser().getId().equals(user.getId())) {
	            throw new UnauthorizedException("You are not authorized to view this record");
	        }
	        return FinancialRecordResponse.toResponse(record);
	    }

	    // Update record
	    public FinancialRecordResponse updateRecord(Long id, UpdateFinancialRecordRequest request, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        FinancialRecord record = recordRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
	        if (!record.getUser().getId().equals(user.getId())) {
	            throw new UnauthorizedException("You are not authorized to update this record");
	        }

	        // sirf jo fields bheje hain woh update karo
	        if (request.getAmount() != null) record.setAmount(request.getAmount());
	        if (request.getType() != null) record.setType(request.getType());
	        if (request.getCategory() != null) record.setCategory(request.getCategory());
	        if (request.getDate() != null) record.setDate(request.getDate());
	        if (request.getNotes() != null) record.setNotes(request.getNotes());

	        return FinancialRecordResponse.toResponse(recordRepository.save(record));
	    }

	    // Soft delete record
	    public void deleteRecord(Long id, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        FinancialRecord record = recordRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
	        if (!record.getUser().getId().equals(user.getId())) {
	            throw new UnauthorizedException("You are not authorized to delete this record");
	        }
	        record.setDeleted(true);
	        recordRepository.save(record);
	    }

	    // Filter by type
	    public List<FinancialRecordResponse> getRecordsByType(RecordType type, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        return FinancialRecordResponse.toResponseList(
	                recordRepository.findByUserAndTypeAndDeletedFalse(user, type));
	    }

	    // Filter by category
	    public List<FinancialRecordResponse> getRecordsByCategory(String category, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        return FinancialRecordResponse.toResponseList(
	                recordRepository.findByUserAndCategoryAndDeletedFalse(user, category));
	    }

	    // Filter by date range
	    public List<FinancialRecordResponse> getRecordsByDateRange(LocalDate start, LocalDate end, String email) {
	        User user = userRepository.findByEmailIgnoreCase(email)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	        return FinancialRecordResponse.toResponseList(
	                recordRepository.findByUserAndDateBetweenAndDeletedFalse(user, start, end));
	    }

}
