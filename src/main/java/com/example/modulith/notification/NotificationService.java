package com.example.modulith.notification;

import com.example.modulith.event.VehicleEnteredEvent;
import com.example.modulith.event.VehicleExitedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @EventListener
    public  void notifyOnVehicleEntry(VehicleEnteredEvent event){
        // Here you can implement the logic to send a notification
        // For example, sending an email or a message to a messaging system
        System.out.println("📩 Notification: Vehicle " + event.vehicleNumber() + " entered at " + event.entryTime());
    }

    @EventListener
    public void notifyOnVehicleExit(VehicleExitedEvent event) {
        // Here you can implement the logic to send a notification
        // For example, sending an email or a message to a messaging system
        System.out.println("📩 Notification: Vehicle " + event.vehicleNumber() + " exited at " + event.exitTime());
    }
}
