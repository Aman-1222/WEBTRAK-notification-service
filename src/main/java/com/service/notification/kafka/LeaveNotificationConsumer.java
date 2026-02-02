package  com.service.notification.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LeaveNotificationConsumer {

    @KafkaListener(topics = "leave-notification", groupId = "notification-group")
    public void consume(String message) {

        System.out.println("=================================");
        System.out.println("LEAVE NOTIFICATION RECEIVED");
        System.out.println(message);
        System.out.println("=================================");
    }
}