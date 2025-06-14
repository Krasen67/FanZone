package fontys.sem3.fanzone.logiclayer.statisticsucs;

import fontys.sem3.fanzone.domain.statisticsdto.TeamsWithMostSalesResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.impl.GetMostPopularTeamsUseCaseImpl;
import fontys.sem3.fanzone.repository.OrderItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetMostPopularTeamsUseCaseImplTest {

    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private GetMostPopularTeamsUseCaseImpl useCase;

    @Test
    void getMostPopularTeams_shouldReturnTopTeams() {
        // Arrange: sample mock data (teamId, ticketsSold)
        Object[] team1 = new Object[]{1L, 100L};
        Object[] team2 = new Object[]{2L, 80L};

        List<Object[]> mockResult = Arrays.asList(team1, team2);

        Pageable pageable = PageRequest.of(0, 5);

        when(orderItemRepository.findTopHomeTeamsByTicketSales(any(Pageable.class)))
                .thenReturn(mockResult);

        // Act
        List<TeamsWithMostSalesResponse> result = useCase.getTeamsWhichSellTheMostTickets();

        // Assert
        assertEquals(2, result.size());

        assertEquals(1L, result.get(0).getTeamId());
        assertEquals(100L, result.get(0).getTicketsSold());

        assertEquals(2L, result.get(1).getTeamId());
        assertEquals(80L, result.get(1).getTicketsSold());

        verify(orderItemRepository).findTopHomeTeamsByTicketSales(eq(pageable));
    }

    @Test
    void getMostPopularTeams_shouldReturnTopTeams_whenEmpty() {

        Pageable pageable = PageRequest.of(0, 5);

        when(orderItemRepository.findTopHomeTeamsByTicketSales(any(Pageable.class)))
                .thenReturn(List.of());

        // Act
        List<TeamsWithMostSalesResponse> result = useCase.getTeamsWhichSellTheMostTickets();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(orderItemRepository).findTopHomeTeamsByTicketSales(eq(pageable));
    }
}