package com.example.modulith.entry;

import com.example.modulith.event.VehicleEnteredEvent;
import com.example.modulith.event.VehicleExitedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExitService {

    @Autowired
    private ParkingEntryRepository parkingEntryRepository;

    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    public void vehicleExit(String vehicleNumber) {
        ParkingEntry entry = parkingEntryRepository.findByVehicleNumberAndActiveTrue(vehicleNumber)
                .orElseThrow(() -> new RuntimeException("🚫 No active entry found for vehicle " + vehicleNumber));

        entry.setExitTime(LocalDateTime.now());
        entry.setActive(false);
        parkingEntryRepository.save(entry);
        applicationEventPublisher.publishEvent(new VehicleExitedEvent(vehicleNumber, entry.getEntryTime(), entry.getExitTime()));
    }
}
