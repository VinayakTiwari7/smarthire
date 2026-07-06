package com.smarthire.service;

import com.smarthire.dto.BatchRequest;
import com.smarthire.dto.BatchResponse;
import com.smarthire.exception.ResourceNotFoundException;
import com.smarthire.model.OnboardingBatch;
import com.smarthire.model.User;
import com.smarthire.repository.BatchRepository;
import com.smarthire.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BatchService {

    private final BatchRepository batchRepository;
    private final UserRepository userRepository;

    public BatchResponse createBatch(BatchRequest request) {
        User manager = userRepository.findById(request.managerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + request.managerId()));

        OnboardingBatch batch = OnboardingBatch.builder()
                .batchName(request.batchName())
                .startDate(request.startDate())
                .manager(manager)
                .build();

        batchRepository.save(batch);
        return mapToResponse(batch);
    }

    public List<BatchResponse> getAllBatches() {
        return batchRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public BatchResponse getBatchById(Long id) {
        OnboardingBatch batch = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Batch not found with id: " + id));
        return mapToResponse(batch);
    }

    public void deleteBatch(Long id) {
        OnboardingBatch batch = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Batch not found with id: " + id));
        batchRepository.delete(batch);
    }

    private BatchResponse mapToResponse(OnboardingBatch batch) {
        return new BatchResponse(
                batch.getId(),
                batch.getBatchName(),
                batch.getStartDate(),
                batch.getManager().getName()
        );
    }
}