package fontys.sem3.fanzone.logiclayer.seatucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.SeatRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.SeatEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GenerateSeatUseCaseImplTest {


    @Mock
    private SeatRepository seatRepository;

    @Mock
    private MatchRepository matchRepository;

    @InjectMocks
    private GenerateSeatUseCaseImpl useCase;

    @Test
    void generateSeatsTest(){
        StadiumEntity homeStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        StadiumEntity awayStadium = StadiumEntity.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        TeamEntity homeTeamEntity=TeamEntity.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        TeamEntity awayTeamEntity=TeamEntity.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        CreateMatchRequest createMatchRequest=CreateMatchRequest.builder()
                .homeTeamId(1L)
                .awayTeamId(2L)
                .date(LocalDate.of(2020, 1, 1))
                .stadiumId(homeStadium.getId())
                .build();

        MatchEntity matchEntity = MatchEntity.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        SeatEntity seatEntity = SeatEntity.builder()
                .id(1L)
                .seatLabel("label")
                .seatSection(SeatSection.EAST)
                .match(matchEntity)
                .isAvailable(true)
                .build();

        when(matchRepository.findById(any(Long.class))).thenReturn(Optional.ofNullable(matchEntity));
        when(seatRepository.save(any(SeatEntity.class))).thenReturn(seatEntity);

        useCase.generateSeats(matchEntity.getId());

        verify(matchRepository).findById(eq(matchEntity.getId()));
        verify(seatRepository, atLeastOnce()).save(any(SeatEntity.class));
    }
}