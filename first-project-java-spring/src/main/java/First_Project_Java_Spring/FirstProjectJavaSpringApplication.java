package First_Project_Java_Spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
public class FirstProjectJavaSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstProjectJavaSpringApplication.class, args);
	}
}

@Controller
class HelloController {

	@GetMapping("/")
	@ResponseBody
	public String hello() { return "Hello Angel, in my first Spring controller."; }

	@GetMapping("/greeting")
	public String greeting(@RequestParam(name = "name", required = false, defaultValue = "World") String name, Model model) {
		model.addAttribute("name", name);
		return "greeting";
	}
}