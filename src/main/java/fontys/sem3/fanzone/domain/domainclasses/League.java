package fontys.sem3.fanzone.domain.domainclasses;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class League {
    private Long id;
    @NotNull
    private String name;
}
