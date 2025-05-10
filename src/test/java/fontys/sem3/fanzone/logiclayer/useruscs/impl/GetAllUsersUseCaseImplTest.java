package fontys.sem3.fanzone.logiclayer.useruscs.impl;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.domain.userdto.GetAllUsersResponse;
import fontys.sem3.fanzone.repository.UserRepository;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllUsersUseCaseImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private GetAllUsersUseCaseImpl getAllUsersUseCase;


    @Test
    public void shouldReturnAllUsersWhenRepositoryHasUsers(){
        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        UserEntity userEntity2 = UserEntity.builder()
                .id(2L)
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        when(userRepository.findAll()).thenReturn(List.of(userEntity, userEntity2));

        GetAllUsersResponse result=getAllUsersUseCase.getAllUsers();

        assertNotNull(result);
        assertEquals(result.getUsers().size(), 2);
        assertEquals(1L, result.getUsers().get(0).getId());
        assertEquals(2L, result.getUsers().get(1).getId());
        verify(userRepository).findAll();
    }

    @Test
    public void shouldReturnEmptyListWhenNoUsersFound() {
        when(userRepository.findAll()).thenReturn(List.of());

        GetAllUsersResponse result = getAllUsersUseCase.getAllUsers();

        assertNotNull(result);
        assertTrue(result.getUsers().isEmpty());
        verify(userRepository).findAll();
    }

}