package fontys.sem3.fanzone.domain.statisticsdto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class NumberOfUsersPerTypeResponse {
    private int numberOfAdmins;
    private int numberOfCustomers;
}
