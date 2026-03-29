package ma.fstg.security.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controleur principal qui associe les URLs aux vues HTML
 */
@Controller
public class MainController {

    @GetMapping("/")
    public String accueil() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/admin/panel")
    public String adminPanel() {
        return "admin";
    }

    @GetMapping("/user/espace")
    public String userEspace() {
        return "user";
    }
}