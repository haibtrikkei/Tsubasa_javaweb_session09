package ra.demo_change_language.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Locale;

@Controller
@RequestMapping(value = {"/","/home"})
public class HelloController {
    @GetMapping
    public String home(Model model){
        model.addAttribute("name","Nguyễn Van Bình");
        return "home";
    }

    @GetMapping("/change-language")
    public String chageLanguage(@RequestParam("lang")String language, HttpSession session){
        Locale local = new  Locale(language);
        session.setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME,local);
        return "redirect:/home";
    }
}
