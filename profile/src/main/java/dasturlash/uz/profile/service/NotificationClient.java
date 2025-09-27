package dasturlash.uz.profile.service;

import dasturlash.uz.profile.dto.notification.NotificationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "notification")
public interface NotificationClient {

    @GetMapping("/api/v1/notification/{phoneNumber}")
    ResponseEntity<List<NotificationDTO>> getNotificationsByPhoneNumber(@PathVariable String phoneNumber);

}
