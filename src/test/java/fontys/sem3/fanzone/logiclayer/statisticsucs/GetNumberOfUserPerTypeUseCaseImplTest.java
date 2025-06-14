package fontys.sem3.fanzone.logiclayer.statisticsucs;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.domain.statisticsdto.NumberOfUsersPerTypeResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.impl.GetNumberOfUserPerTypeUseCaseImpl;
import fontys.sem3.fanzone.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetNumberOfUserPerTypeUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private GetNumberOfUserPerTypeUseCaseImpl useCase;

    @Test
    void getNumberOfUserPerType_shouldReturnCorrectCounts() {
        // Arrange
        when(userRepository.countByRole(UserRole.ADMIN)).thenReturn(5L);
        when(userRepository.countByRole(UserRole.CUSTOMER)).thenReturn(15L);

        // Act
        NumberOfUsersPerTypeResponse result = useCase.getNumberOfUserPerTypeUseCase();

        // Assert
        assertNotNull(result);
        assertEquals(5, result.getNumberOfAdmins());
        assertEquals(15, result.getNumberOfCustomers());

        // Verify
        verify(userRepository).countByRole(eq(UserRole.ADMIN));
        verify(userRepository).countByRole(eq(UserRole.CUSTOMER));
    }

    @Test
    void getNumberOfUserPerType_shouldReturnZerosWhenEmpty() {
        // Arrange
        when(userRepository.countByRole(any(UserRole.class))).thenReturn(0L);

        // Act
        NumberOfUsersPerTypeResponse result = useCase.getNumberOfUserPerTypeUseCase();

        // Assert
        assertNotNull(result);
        assertEquals(0, result.getNumberOfAdmins());
        assertEquals(0, result.getNumberOfCustomers());

        // Verify both roles were checked
        verify(userRepository).countByRole(eq(UserRole.ADMIN));
        verify(userRepository).countByRole(eq(UserRole.CUSTOMER));
    }
}