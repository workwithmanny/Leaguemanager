package ie.dbs.leaguemanager.fixture;

import ie.dbs.leaguemanager.team.Team;
import ie.dbs.leaguemanager.team.TeamNotFoundException;
import ie.dbs.leaguemanager.team.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class FixtureService {

    private static final Logger logger = LoggerFactory.getLogger(FixtureService.class);
    private final FixtureRepository fixtureRepository;
    private final TeamRepository teamRepository;

    public FixtureService(FixtureRepository fixtureRepository,
                          TeamRepository teamRepository) {
        this.fixtureRepository = fixtureRepository;
        this.teamRepository = teamRepository;
    }

    @Transactional(readOnly = true)
    public List<Fixture> getFixtures() {
        return fixtureRepository.findAllByOrderByMatchDateAsc();
    }

    @Transactional(readOnly = true)
    public Fixture getFixtureById(Long id) {
        return fixtureRepository.findById(id).orElse(null);
    }

    @Transactional
    public Fixture createFixture(FixtureForm form) {
        logger.info("Creating fixture between team {} and team {}", form.getHomeTeamId(), form.getAwayTeamId());

        Team homeTeam = teamRepository.findById(form.getHomeTeamId())
                .orElseThrow(() -> new TeamNotFoundException(form.getHomeTeamId()));
        Team awayTeam = teamRepository.findById(form.getAwayTeamId())
                .orElseThrow(() -> new TeamNotFoundException(form.getAwayTeamId()));

        Fixture fixture = new Fixture(homeTeam, awayTeam, form.getMatchDate());
        return fixtureRepository.save(fixture);
    }

    @Transactional
    public boolean recordResult(Long id, Integer homeScore, Integer awayScore) {
        logger.info("Recording result {}-{} for fixture {}", homeScore, awayScore, id);
        Fixture fixture = fixtureRepository.findById(id).orElse(null);

        if (fixture == null) {
            return false;
        }

        fixture.setHomeScore(homeScore);
        fixture.setAwayScore(awayScore);
        fixtureRepository.save(fixture);
        return true;
    }

    @Transactional
    public boolean deleteFixture(Long id) {
        logger.info("Deleting fixture {}", id);
        if (!fixtureRepository.existsById(id)) {
            return false;
        }

        fixtureRepository.deleteById(id);
        return true;

    }

    @Transactional(readOnly = true)
    public List<LeagueTableRow> getLeagueTable() {
        Map<Long, LeagueTableRow> rows = new LinkedHashMap<>();

        for (Team team : teamRepository.findAll()) {
            rows.put(team.getId(), new LeagueTableRow(team));
        }
        // skip matches that haven't been played yet
        for (Fixture fixture : fixtureRepository.findAll()) {
            if (!fixture.isPlayed()) {
                continue;
            }

            rows.get(fixture.getHomeTeam().getId())
                    .addResult(fixture.getHomeScore(), fixture.getAwayScore());
            rows.get(fixture.getAwayTeam().getId())
                    .addResult(fixture.getAwayScore(), fixture.getHomeScore());
        }

        List<LeagueTableRow> table = new ArrayList<>(rows.values());
        table.sort(Comparator.comparing(LeagueTableRow::getPoints).reversed()
                .thenComparing(Comparator.comparing(LeagueTableRow::getGoalDifference).reversed())
                .thenComparing(Comparator.comparing(LeagueTableRow::getGoalsFor).reversed()));

        return table;
    }
}
