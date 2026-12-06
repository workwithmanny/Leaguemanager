package ie.dbs.leaguemanager.player;

import ie.dbs.leaguemanager.team.Team;
import ie.dbs.leaguemanager.team.TeamRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@ActiveProfiles("test")
class PlayerRepositoryTest {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private TeamRepository teamRepository;

    private Team rovers;
    private Team united;

    @BeforeEach
    void setUp() {
        rovers = teamRepository.save(new Team("Rovers", "Moses Super"));
        united = teamRepository.save(new Team("United", "John Doe"));

        playerRepository.save(new Player("Moses", "Super", "Forward", 9, rovers));
        playerRepository.save(new Player("Jack", "Byrne", "Midfielder", 8, rovers));
        playerRepository.save(new Player("Sean", "Kelly", "Defender", 4, united));
    }

    @Test
    void shouldFindThatTeamHasPlayers() {
        assertTrue(playerRepository.existsByTeamId(rovers.getId()));
    }

    @Test
    void shouldFindThatEmptyTeamHasNoPlayers() {
        Team empty = teamRepository.save(new Team("Empty FC", "Nobody Here"));

        assertFalse(playerRepository.existsByTeamId(empty.getId()));
    }

    @Test
    void shouldCountPlayersInTeam() {
        assertEquals(2, playerRepository.countByTeamId(rovers.getId()));
    }

    @Test
    void shouldFindPlayersNotInTeam() {
        List<Player> others = playerRepository.findByTeamIdNot(rovers.getId());

        assertEquals(1, others.size());
        assertEquals("Sean", others.get(0).getFirstName());
    }
}