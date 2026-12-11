package ie.dbs.leaguemanager.user;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class ProfileController {

    private final UserAccountService userAccountService;

    public ProfileController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @GetMapping("/profile")
    public String showProfile(Principal principal, Model model) {
        model.addAttribute("account", userAccountService.findByUsername(principal.getName()));
        return "user/profile";
    }
}