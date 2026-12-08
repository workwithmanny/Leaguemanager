package ie.dbs.leaguemanager.team;

import ie.dbs.leaguemanager.fixture.FixtureRepository;
import ie.dbs.leaguemanager.player.PlayerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TeamServiceTest {

    private TeamRepository teamRepository;
    private PlayerRepository playerRepository;
    private TeamService teamService;

    @BeforeEach
    void setUp() {
        teamRepository = mock(TeamRepository.class);
        playerRepository = mock(PlayerRepository.class);
        teamService = new TeamService(teamRepository, playerRepository, mock(FixtureRepository.class));
    }

    @Test
    void shouldReturnTeamWhenIdExists() {
        Team team = new Team("Man Utd", "Moses Super");
        team.setId(1L);
        when(teamRepository.findById(1L)).thenReturn(Optional.of(team));

        Team result = teamService.getTeamById(1L);

        assertEquals("Man Utd", result.getName());
    }

    @Test
    void shouldThrowWhenTeamDoesNotExist() {
        when(teamRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(TeamNotFoundException.class, () -> teamService.getTeamById(999L));
    }

    @Test
    void shouldDeleteTeamWhenItExists() {
        when(teamRepository.existsById(1L)).thenReturn(true);

        boolean deleted = teamService.deleteTeam(1L);

        assertTrue(deleted);
        verify(teamRepository).deleteById(1L);
    }

    @Test
    void shouldNotDeleteWhenTeamDoesNotExist() {
        when(teamRepository.existsById(999L)).thenReturn(false);

        boolean deleted = teamService.deleteTeam(999L);

        assertFalse(deleted);
        verify(teamRepository, never()).deleteById(anyLong());
    }
}