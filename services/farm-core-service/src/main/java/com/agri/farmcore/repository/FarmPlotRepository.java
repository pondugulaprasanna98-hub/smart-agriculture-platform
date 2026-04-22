package com.agri.farmcore.repository;

import com.agri.farmcore.model.FarmPlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmPlotRepository extends JpaRepository<FarmPlot, Long> {
}
