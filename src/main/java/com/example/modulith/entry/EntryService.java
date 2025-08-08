package com.example.modulith.entry;

import com.example.modulith.event.VehicleEnteredEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EntryService {

    @Autowired
    private ParkingEntryRepository parkingEntryRepository;

    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    public void vehicleEntry(String vehicleNumber) {
        ParkingEntry parkingEntry = new ParkingEntry(null, vehicleNumber, LocalDateTime.now(), null, true);
        parkingEntryRepository.save(parkingEntry);
        applicationEventPublisher.publishEvent(new VehicleEnteredEvent(vehicleNumber,parkingEntry.getEntryTime()));
    }
}
