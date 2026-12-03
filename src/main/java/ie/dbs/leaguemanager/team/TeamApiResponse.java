package ie.dbs.leaguemanager.team;

public class TeamApiResponse {

    private Long id;
    private String name;
    private String managerName;
    private long playerCount;

    public TeamApiResponse() {
    }

    public TeamApiResponse(Long id, String name, String managerName, long playerCount) {
        this.id = id;
        this.name = name;
        this.managerName = managerName;
        this.playerCount = playerCount;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManagerName() {
        return managerName;
    }

    public long getPlayerCount() {
        return playerCount;
    }
}