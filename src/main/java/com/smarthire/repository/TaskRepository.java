package com.smarthire.repository;

import com.smarthire.model.Task;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.smarthire.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query("SELECT t FROM Task t WHERE t.dueDate < CURRENT_DATE AND t.status <> com.smarthire.model.TaskStatus.DONE")
    List<Task> findOverdueTasks();

    @Query("SELECT t FROM Task t WHERE t.assignedTo.id = :userId")
    List<Task> findByAssignedToId(@Param("userId") Long userId);

    @Query("SELECT t FROM Task t WHERE t.batch.id = :batchId AND t.status = :status")
    List<Task> findByBatchIdAndStatus(@Param("batchId") Long batchId, @Param("status") TaskStatus status);
}