package ie.dbs.leaguemanager.fixture;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FixtureRepository extends JpaRepository<Fixture, Long> {

    List<Fixture> findAllByOrderByMatchDateAsc();

    boolean existsByHomeTeamIdOrAwayTeamId(Long homeTeamId, Long awayTeamId);
}