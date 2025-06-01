package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.websocketsdto.NotificationMessage;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@AllArgsConstructor
@RequestMapping("notifications")
public class NotificationController {
    private final SimpMessagingTemplate messagingTemplate;

    // Private notification endpoint
    @PostMapping("/private")
    public ResponseEntity<Void> sendPrivateNotification(@RequestBody NotificationMessage message) {
        // Send to specific user using their username (or other unique identifier)
        messagingTemplate.convertAndSendToUser(message.getTo(), "/queue/private", message);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
