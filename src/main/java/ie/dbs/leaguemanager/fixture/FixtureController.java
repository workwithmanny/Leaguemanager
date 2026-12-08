package ie.dbs.leaguemanager.fixture;

import ie.dbs.leaguemanager.team.TeamService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fixtures")
public class FixtureController {

    private final FixtureService fixtureService;
    private final TeamService teamService;

    public FixtureController(FixtureService fixtureService,
                             TeamService teamService) {
        this.fixtureService = fixtureService;
        this.teamService = teamService;
    }

    @GetMapping
    public String listFixtures(Model model) {
        model.addAttribute("fixtures", fixtureService.getFixtures());
        return "fixture/list";
    }

    @GetMapping("/table")
    public String showLeagueTable(Model model) {
        model.addAttribute("table", fixtureService.getLeagueTable());
        return "fixture/table";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("fixtureForm", new FixtureForm());
        model.addAttribute("teams", teamService.getTeams());
        return "fixture/form";
    }

    @PostMapping
    public String createFixture(@Valid @ModelAttribute("fixtureForm") FixtureForm fixtureForm,
                                BindingResult bindingResult,
                                Model model) {
        if (fixtureForm.getHomeTeamId() != null
                && fixtureForm.getHomeTeamId().equals(fixtureForm.getAwayTeamId())) {
            bindingResult.rejectValue("awayTeamId", "team.same", "A team cannot play against itself");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("teams", teamService.getTeams());
            return "fixture/form";
        }

        fixtureService.createFixture(fixtureForm);
        return "redirect:/fixtures";
    }

    @GetMapping("/{id}/result")
    public String showResultForm(@PathVariable Long id, Model model) {
        Fixture fixture = fixtureService.getFixtureById(id);

        if (fixture == null) {
            return "redirect:/fixtures";
        }

        model.addAttribute("fixture", fixture);
        model.addAttribute("resultForm", new ResultForm(fixture.getHomeScore(), fixture.getAwayScore()));
        return "fixture/result";
    }

    @PostMapping("/{id}/result")
    public String saveResult(@PathVariable Long id,
                             @Valid @ModelAttribute("resultForm") ResultForm resultForm,
                             BindingResult bindingResult,
                             Model model) {
        Fixture fixture = fixtureService.getFixtureById(id);

        if (fixture == null) {
            return "redirect:/fixtures";
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("fixture", fixture);
            return "fixture/result";
        }

        fixtureService.recordResult(id, resultForm.getHomeScore(), resultForm.getAwayScore());
        return "redirect:/fixtures";
    }

    @PostMapping("/{id}/delete")
    public String deleteFixture(@PathVariable Long id) {
        fixtureService.deleteFixture(id);
        return "redirect:/fixtures";
    }
}