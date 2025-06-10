package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateRequest;
import fontys.sem3.fanzone.domain.matchdto.GetMatchesWIthAvailableSeatsAndFutureDateResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetUpcomingMatchesWIthAvailableSeatsUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GetUpcomingMatchesWIthAvailableSeatsUseCaseImpl implements GetUpcomingMatchesWIthAvailableSeatsUseCase {
    private MatchRepository matchRepository;
    private MatchConverter matchConverter;


    @Override
    public GetMatchesWIthAvailableSeatsAndFutureDateResponse getUpcomingMatchesWithAvailableSeats(GetMatchesWIthAvailableSeatsAndFutureDateRequest request) {
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());
        Page<MatchEntity> page = matchRepository.findUpcomingMatchesWithAvailableSeats(pageable);

        List<Match> matches = matchConverter.convertMatches(page.getContent());

        return GetMatchesWIthAvailableSeatsAndFutureDateResponse.builder()
                .matches(matches)
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .totalItems((int)page.getTotalElements())
                .build();
    }
}
