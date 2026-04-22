package com.agri.farmcore.repository;

import com.agri.farmcore.model.FarmTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmTaskRepository extends JpaRepository<FarmTask, Long> {
}
