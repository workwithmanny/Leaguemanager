package ie.dbs.leaguemanager.fixture;

import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class FixtureForm {

    @NotNull(message = "Please select a home team")
    private Long homeTeamId;

    @NotNull(message = "Please select an away team")
    private Long awayTeamId;

    @NotNull(message = "Match date is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate matchDate;

    public FixtureForm() {
    }

    public FixtureForm(Long homeTeamId, Long awayTeamId, LocalDate matchDate) {
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.matchDate = matchDate;
    }

    public Long getHomeTeamId() {
        return homeTeamId;
    }

    public void setHomeTeamId(Long homeTeamId) {
        this.homeTeamId = homeTeamId;
    }

    public Long getAwayTeamId() {
        return awayTeamId;
    }

    public void setAwayTeamId(Long awayTeamId) {
        this.awayTeamId = awayTeamId;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }
}