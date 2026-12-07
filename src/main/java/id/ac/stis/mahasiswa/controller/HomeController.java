package id.ac.stis.mahasiswa.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class HomeController {
    @GetMapping("/hello")
    public String hello(Model model) {
        model.addAttribute("message", "Spring Boot berjalan!");
        return "hello";
    }
    @GetMapping("/")
    public String index() {
        return "index";
    }
}