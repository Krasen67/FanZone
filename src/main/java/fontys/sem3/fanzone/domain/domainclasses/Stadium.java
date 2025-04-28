package fontys.sem3.fanzone.domain.domainclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Stadium {
    private  Long id;
    private String name;
    private String location;
    private int capacity;

}
