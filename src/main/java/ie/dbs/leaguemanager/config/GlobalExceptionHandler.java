package ie.dbs.leaguemanager.config;

import ie.dbs.leaguemanager.team.TeamNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TeamNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTeamNotFound(TeamNotFoundException exception, Model model) {
        model.addAttribute("errorMessage", exception.getMessage());
        return "error/not-found";
    }
}