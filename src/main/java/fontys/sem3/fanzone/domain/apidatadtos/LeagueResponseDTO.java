package fontys.sem3.fanzone.domain.apidatadtos;

import lombok.Data;

import java.util.List;

@Data
public class LeagueResponseDTO {
    private List<LeagueDTO> leagues;
}
