package ie.dbs.leaguemanager.team;

public class TeamNotFoundException extends RuntimeException {

    public TeamNotFoundException(Long teamId) {
        super("Team not found with id " + teamId);
    }
}