package ie.dbs.leaguemanager.fixture;

import ie.dbs.leaguemanager.team.Team;

public class LeagueTableRow {

    private final Team team;
    private int played;
    private int won;
    private int drawn;
    private int lost;
    private int goalsFor;
    private int goalsAgainst;

    public LeagueTableRow(Team team) {
        this.team = team;
    }

    public void addResult(int scored, int conceded) {
        played++;
        goalsFor += scored;
        goalsAgainst += conceded;

        if (scored > conceded) {
            won++;
        } else if (scored == conceded) {
            drawn++;
        } else {
            lost++;
        }
    }

    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    public int getPoints() {
        return won * 3 + drawn;
    }

    public Team getTeam() {
        return team;
    }

    public int getPlayed() {
        return played;
    }

    public int getWon() {
        return won;
    }

    public int getDrawn() {
        return drawn;
    }

    public int getLost() {
        return lost;
    }

    public int getGoalsFor() {
        return goalsFor;
    }

    public int getGoalsAgainst() {
        return goalsAgainst;
    }
}