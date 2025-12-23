package pixel.academy.second;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LanguageRestController {

    @GetMapping("/en")
    public String englishGreeting() {
        return "Hello!";
    }

    @GetMapping("/ro")
    public String romanianGreeting() {
        return "Noroc!";
    }

    @GetMapping("/ru")
    public String russianGreeting() {
        return "Привет!";
    }
}
