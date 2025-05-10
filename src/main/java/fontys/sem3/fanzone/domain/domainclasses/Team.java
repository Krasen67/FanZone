package fontys.sem3.fanzone.domain.domainclasses;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;



@AllArgsConstructor
@Builder
@Data
public class Team {
    private long id;

    @NotBlank
    private String name;

    @NotBlank
    private String abbreviation;

    @NotNull
    private Stadium stadium;

    @NotNull
    private int yearFormed;

    @NotBlank
    private String logoURL;
}
