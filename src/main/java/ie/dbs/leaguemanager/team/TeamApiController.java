package ie.dbs.leaguemanager.team;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamApiController {

    private final TeamService teamService;

    public TeamApiController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public ResponseEntity<List<TeamApiResponse>> getTeams() {
        return ResponseEntity.ok(teamService.getTeamApiList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeamApiResponse> getTeam(@PathVariable Long id) {
        TeamApiResponse team = teamService.getTeamApiById(id);

        if (team == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(team);
    }

    @PostMapping
    public ResponseEntity<TeamApiResponse> createTeam(@Valid @RequestBody TeamApiRequest request) {
        TeamApiResponse created = teamService.createTeamApi(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeamApiResponse> updateTeam(@PathVariable Long id,
                                                      @Valid @RequestBody TeamApiRequest request) {
        TeamApiResponse updated = teamService.updateTeamApi(id, request);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        if (teamService.getTeamApiById(id) == null)
            {
                return ResponseEntity.notFound().build();
            }

            if (teamService.hasPlayers(id)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }

            teamService.deleteTeam(id);
            return ResponseEntity.noContent().build();
        }
    }