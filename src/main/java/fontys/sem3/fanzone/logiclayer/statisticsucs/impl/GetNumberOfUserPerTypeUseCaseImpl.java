package fontys.sem3.fanzone.logiclayer.statisticsucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.domain.statisticsdto.NumberOfUsersPerTypeResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.GetNumberOfUserPerTypeUseCase;
import fontys.sem3.fanzone.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GetNumberOfUserPerTypeUseCaseImpl implements GetNumberOfUserPerTypeUseCase {

    private UserRepository userRepository;

    @Override
    public NumberOfUsersPerTypeResponse getNumberOfUserPerTypeUseCase() {
        int numberOfAdmins = 0;
        int numberOfCustomers = 0;

        for(UserRole role : UserRole.values()) {
            long count = userRepository.countByRole(role);
            if (role == UserRole.ADMIN) {
                numberOfAdmins = (int) count;
            } else if (role == UserRole.CUSTOMER) {
                numberOfCustomers = (int) count;
            }        }

        return NumberOfUsersPerTypeResponse.builder()
                .numberOfAdmins(numberOfAdmins)
                .numberOfCustomers(numberOfCustomers)
                .build();
    }
}
