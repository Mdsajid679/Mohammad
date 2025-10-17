package sunflower.sunflower_projict_in_war;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@RequestMapping("/test")
	public String test()
	{
		return "Hello My Dear friends";
	}
	@RequestMapping("/home")
	public String home()
	{
		return "welcome to my war file project";
	}

}
