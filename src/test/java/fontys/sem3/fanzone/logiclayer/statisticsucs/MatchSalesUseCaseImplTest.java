package fontys.sem3.fanzone.logiclayer.statisticsucs;

import fontys.sem3.fanzone.domain.statisticsdto.MatchSalesStatisticResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.impl.MatchSalesUseCaseImpl;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MatchSalesUseCaseImplTest {

    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private MatchSalesUseCaseImpl useCase;

    @Test
    void getMostSoldOutMatches_shouldReturnTopMatches() {
        // Arrange: sample mock data (matchId, ticketsSold)
        Object[] match1 = new Object[]{1L, 150L};
        Object[] match2 = new Object[]{2L, 120L};
        Object[] match3 = new Object[]{3L, 100L};
        List<Object[]> mockResult = Arrays.asList(match1, match2, match3);

        Pageable pageable = PageRequest.of(0, 3);
        when(orderItemRepository.findTopMatchSales(any(Pageable.class))).thenReturn(mockResult);

        // Act
        List<MatchSalesStatisticResponse> result = useCase.getMostSoldOutMatches();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());

        assertEquals(1L, result.get(0).getMatchId());
        assertEquals(150L, result.get(0).getTicketsSold());

        assertEquals(2L, result.get(1).getMatchId());
        assertEquals(120L, result.get(1).getTicketsSold());

        assertEquals(3L, result.get(2).getMatchId());
        assertEquals(100L, result.get(2).getTicketsSold());

        // Verify the repository call with any Pageable argument
        verify(orderItemRepository).findTopMatchSales(eq(pageable));
    }

    @Test
    void getMostSoldOutMatches_shouldReturnEmptyListWhenNoResults() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 3);
        when(orderItemRepository.findTopMatchSales(any(Pageable.class))).thenReturn(List.of());

        // Act
        List<MatchSalesStatisticResponse> result = useCase.getMostSoldOutMatches();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        // Verify the repository call
        verify(orderItemRepository).findTopMatchSales(eq(pageable));
    }
}