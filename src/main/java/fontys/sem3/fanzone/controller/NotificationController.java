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
        // Ensure the destination starts with `/user/` (Spring adds this automatically)
        messagingTemplate.convertAndSendToUser(
                message.getTo(),  // username (e.g., "admin")
                "/queue/private", // destination (Spring converts to `/user/{username}/queue/private`)
                message
        );
        System.out.println("Sent to: /user/" + message.getTo() + "/queue/private");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
