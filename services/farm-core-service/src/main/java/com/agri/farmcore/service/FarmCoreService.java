package com.agri.farmcore.service;

import com.agri.farmcore.api.dto.CreateFarmerRequest;
import com.agri.farmcore.api.dto.CreatePlotRequest;
import com.agri.farmcore.api.dto.CreateTaskRequest;
import com.agri.farmcore.model.FarmPlot;
import com.agri.farmcore.model.FarmTask;
import com.agri.farmcore.model.Farmer;
import com.agri.farmcore.repository.FarmPlotRepository;
import com.agri.farmcore.repository.FarmTaskRepository;
import com.agri.farmcore.repository.FarmerRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FarmCoreService {

    private final FarmerRepository farmerRepository;
    private final FarmPlotRepository farmPlotRepository;
    private final FarmTaskRepository farmTaskRepository;

    public FarmCoreService(
        FarmerRepository farmerRepository,
        FarmPlotRepository farmPlotRepository,
        FarmTaskRepository farmTaskRepository
    ) {
        this.farmerRepository = farmerRepository;
        this.farmPlotRepository = farmPlotRepository;
        this.farmTaskRepository = farmTaskRepository;
    }

    public List<Farmer> getFarmers() {
        return farmerRepository.findAll();
    }

    public Farmer createFarmer(CreateFarmerRequest request) {
        return farmerRepository.save(new Farmer(request.name(), request.phone()));
    }

    public List<FarmPlot> getPlots() {
        return farmPlotRepository.findAll();
    }

    public FarmPlot createPlot(CreatePlotRequest request) {
        Farmer farmer = farmerRepository.findById(request.farmerId())
            .orElseThrow(() -> new IllegalArgumentException("Farmer not found: " + request.farmerId()));
        return farmPlotRepository.save(new FarmPlot(request.name(), request.areaAcres(), farmer));
    }

    public List<FarmTask> getTasks() {
        return farmTaskRepository.findAll();
    }

    public FarmTask createTask(CreateTaskRequest request) {
        FarmPlot plot = farmPlotRepository.findById(request.plotId())
            .orElseThrow(() -> new IllegalArgumentException("Plot not found: " + request.plotId()));
        return farmTaskRepository.save(new FarmTask(request.title(), request.dueDate(), request.status(), plot));
    }
}
