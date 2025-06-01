package fontys.sem3.fanzone.domain.websocketsdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NotificationMessage {
    private String to;
    private String text;
}
