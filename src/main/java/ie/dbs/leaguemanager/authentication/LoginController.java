package ie.dbs.leaguemanager.authentication;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "authentication/login";

    }
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "authentication/access-denied";
    }
}