package ie.dbs.leaguemanager.fixture;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ResultForm {

    @NotNull(message = "Home score is required")
    @Min(value = 0, message = "Score cannot be negative")
    @Max(value = 50, message = "Score cannot be more than 50")
    private Integer homeScore;

    @NotNull(message = "Away score is required")
    @Min(value = 0, message = "Score cannot be negative")
    @Max(value = 50, message = "Score cannot be more than 50")
    private Integer awayScore;

    public ResultForm() {
    }

    public ResultForm(Integer homeScore, Integer awayScore) {
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public Integer getHomeScore() {
        return homeScore;
    }

    public void setHomeScore(Integer homeScore) {
        this.homeScore = homeScore;
    }

    public Integer getAwayScore() {
        return awayScore;
    }

    public void setAwayScore(Integer awayScore) {
        this.awayScore = awayScore;
    }
}