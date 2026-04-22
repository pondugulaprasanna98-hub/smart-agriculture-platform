package com.agri.farmcore.config;

import com.agri.farmcore.model.FarmPlot;
import com.agri.farmcore.model.FarmTask;
import com.agri.farmcore.model.FarmTask.TaskStatus;
import com.agri.farmcore.model.Farmer;
import com.agri.farmcore.repository.FarmPlotRepository;
import com.agri.farmcore.repository.FarmTaskRepository;
import com.agri.farmcore.repository.FarmerRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
        FarmerRepository farmerRepository,
        FarmPlotRepository farmPlotRepository,
        FarmTaskRepository farmTaskRepository
    ) {
        return args -> {
            if (farmerRepository.count() > 0) {
                return;
            }

            Farmer farmer = farmerRepository.save(new Farmer("Ravi Kumar", "9876543210"));
            FarmPlot plot = farmPlotRepository.save(new FarmPlot("North Plot", 3.5, farmer));
            farmTaskRepository.save(new FarmTask("Soil moisture check", LocalDate.now().plusDays(1), TaskStatus.PENDING, plot));
        };
    }
}
