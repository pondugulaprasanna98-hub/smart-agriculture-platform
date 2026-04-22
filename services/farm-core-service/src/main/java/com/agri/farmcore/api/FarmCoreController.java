package com.agri.farmcore.api;

import com.agri.farmcore.api.dto.CreateFarmerRequest;
import com.agri.farmcore.api.dto.CreatePlotRequest;
import com.agri.farmcore.api.dto.CreateTaskRequest;
import com.agri.farmcore.api.dto.FarmerResponse;
import com.agri.farmcore.api.dto.PlotResponse;
import com.agri.farmcore.api.dto.TaskResponse;
import com.agri.farmcore.model.FarmPlot;
import com.agri.farmcore.model.FarmTask;
import com.agri.farmcore.model.Farmer;
import com.agri.farmcore.service.FarmCoreService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/farm-core")
public class FarmCoreController {

    private final FarmCoreService farmCoreService;

    public FarmCoreController(FarmCoreService farmCoreService) {
        this.farmCoreService = farmCoreService;
    }

    @GetMapping("/farmers")
    public List<FarmerResponse> getFarmers() {
        return farmCoreService.getFarmers().stream().map(this::toFarmerResponse).toList();
    }

    @PostMapping("/farmers")
    @ResponseStatus(HttpStatus.CREATED)
    public FarmerResponse createFarmer(@Valid @RequestBody CreateFarmerRequest request) {
        return toFarmerResponse(farmCoreService.createFarmer(request));
    }

    @GetMapping("/plots")
    public List<PlotResponse> getPlots() {
        return farmCoreService.getPlots().stream().map(this::toPlotResponse).toList();
    }

    @PostMapping("/plots")
    @ResponseStatus(HttpStatus.CREATED)
    public PlotResponse createPlot(@Valid @RequestBody CreatePlotRequest request) {
        return toPlotResponse(farmCoreService.createPlot(request));
    }

    @GetMapping("/tasks")
    public List<TaskResponse> getTasks() {
        return farmCoreService.getTasks().stream().map(this::toTaskResponse).toList();
    }

    @PostMapping("/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
        return toTaskResponse(farmCoreService.createTask(request));
    }

    private FarmerResponse toFarmerResponse(Farmer farmer) {
        return new FarmerResponse(farmer.getId(), farmer.getName(), farmer.getPhone());
    }

    private PlotResponse toPlotResponse(FarmPlot plot) {
        return new PlotResponse(plot.getId(), plot.getName(), plot.getAreaAcres(), plot.getFarmer().getId());
    }

    private TaskResponse toTaskResponse(FarmTask task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDueDate(), task.getStatus(), task.getPlot().getId());
    }
}
