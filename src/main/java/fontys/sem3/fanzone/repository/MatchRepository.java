package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.repository.entities.MatchEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MatchRepository extends JpaRepository<MatchEntity, Long> {
    @Query("SELECT m FROM MatchEntity m WHERE NOT EXISTS (SELECT t FROM TicketEntity t WHERE t.match = m)")
    List<MatchEntity> findMatchesWithoutTickets();
    @Query("SELECT m FROM MatchEntity m WHERE " +
            "LOWER(m.homeTeam.name) LIKE LOWER(CONCAT('%', :teamName, '%')) OR " +
            "LOWER(m.awayTeam.name) LIKE LOWER(CONCAT('%', :teamName, '%'))")
    Page<MatchEntity> findByTeamName(String teamName,Pageable pageable);
    @Query("SELECT m FROM MatchEntity m WHERE " +
            "m.homeTeam.league.id = :leagueId OR " +
            "m.awayTeam.league.id = :leagueId")
    Page<MatchEntity> findByLeagueId(Long leagueId,Pageable pageable);
    @Query("SELECT DISTINCT m FROM MatchEntity m " +
            "WHERE EXISTS (SELECT s FROM SeatEntity s WHERE s.match = m AND s.isAvailable = true) " +
            "AND m.dateAndTime > CURRENT_TIMESTAMP")
    Page<MatchEntity> findUpcomingMatchesWithAvailableSeats(Pageable pageable);
    @Query("SELECT DISTINCT m FROM MatchEntity m " +
            "WHERE EXISTS (SELECT s FROM SeatEntity s WHERE s.match = m AND s.isAvailable = true) " +
            "AND m.dateAndTime > CURRENT_TIMESTAMP " +
            "ORDER BY m.id DESC " +
            "LIMIT 5")
    List<MatchEntity> findTop5UpcomingMatchesWithAvailableSeats();
}
