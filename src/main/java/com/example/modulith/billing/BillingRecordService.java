package com.example.modulith.billing;

import com.example.modulith.event.VehicleExitedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class BillingRecordService {

    @Autowired
    private BillingRecordRepository billingRecordRepository;

    @EventListener
    public void handleVehicleExitedEvent(VehicleExitedEvent event) {

        Duration duration=Duration.between(event.entryTime(),event.exitTime());
        double amount = Math.max(20, (duration.toMinutes() / 60.0) * 50);
        BillingRecord billingRecord = new BillingRecord(null, event.vehicleNumber(), amount, event.entryTime());
        billingRecordRepository.save(billingRecord);
        System.out.println("💰 Billing record created for vehicle " + event.vehicleNumber() + " with amount: " + amount);
    }
}
