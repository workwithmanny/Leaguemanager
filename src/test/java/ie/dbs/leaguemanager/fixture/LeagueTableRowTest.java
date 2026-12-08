package ie.dbs.leaguemanager.fixture;

import ie.dbs.leaguemanager.team.Team;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LeagueTableRowTest {

    private LeagueTableRow row;

    @BeforeEach
    void setUp() {
        row = new LeagueTableRow(new Team("Rovers", "Moses Super"));
    }

    @Test
    void shouldGiveThreePointsForAWin() {
        row.addResult(3, 1);

        assertEquals(1, row.getWon());
        assertEquals(3, row.getPoints());
    }

    @Test
    void shouldGiveOnePointForADraw() {
        row.addResult(2, 2);

        assertEquals(1, row.getDrawn());
        assertEquals(1, row.getPoints());
    }

    @Test
    void shouldGiveNoPointsForALoss() {
        row.addResult(0, 4);

        assertEquals(1, row.getLost());
        assertEquals(0, row.getPoints());
    }

    @Test
    void shouldAddUpSeveralResults() {
        row.addResult(3, 1);
        row.addResult(2, 2);
        row.addResult(0, 1);

        assertEquals(3, row.getPlayed());
        assertEquals(4, row.getPoints());
        assertEquals(5, row.getGoalsFor());
        assertEquals(4, row.getGoalsAgainst());
        assertEquals(1, row.getGoalDifference());
    }
}