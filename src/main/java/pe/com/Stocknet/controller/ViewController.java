package pe.com.Stocknet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

	 @GetMapping("/login")
	    public String login() {
	        return "login"; // <-- login.html
	    }

	    @GetMapping("/")
	    public String home() {
	        return "home"; // <-- home.html
	    }

	    @GetMapping("/admin")
	    public String admin() {
	        return "admin-dashboard"; // <-- admin-dashboard.html
	    }

	    @GetMapping("/403")
	    public String accessDenied() {
	        return "access-denied"; // <-- access-denied.html
	    }
}
