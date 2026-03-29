package com.smart.controller;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.smart.dao.UserRepository;
import com.smart.entities.User;
import com.smart.helper.Message;

@Controller
public class HomeController {

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository UserRepo;

	@RequestMapping("/")
	public String home(Model model) {
		model.addAttribute("title", "Home-Smart Contact Manger");

		return "home";

	}

	@RequestMapping("/about")
	public String about(Model model) {
		model.addAttribute("title", "About-Smart Contact Manger");
		// System.out.println("home page controllerrrrr");

		return "about";

	}

	@RequestMapping("/signup")
	public String signup(Model model) {
		model.addAttribute("title", "Register-Smart Contact Manger");
		model.addAttribute("user", new User());
		// System.out.println("home page controllerrrrr");

		return "signup";

	}

	@RequestMapping(value = "/do_register", method = RequestMethod.POST)
	public String registeruser(@Valid @ModelAttribute("user") User user, BindingResult result1,
			@RequestParam(value = "agreement", defaultValue = "false") boolean agreement, Model model,
			HttpSession session) {

		try {
			if (!agreement) {
				System.out.println("you have not agreed Term and Condition");
				throw new Exception("you have not agreed Term and Condition");
			}

			if (result1.hasErrors()) {
				System.err.println("ERROR " + result1.toString());
				model.addAttribute("user", user);
				return "signup";
			}

			user.setRole("ROLE_User");
			user.setEnabled(true);
			user.setImageUrl("default.png");
			user.setPassword(passwordEncoder.encode(user.getPassword()));

			System.out.println("agreement " + agreement);
			System.out.println("User value " + user);

			User result = this.UserRepo.save(user);

			model.addAttribute("user", new User());

			session.setAttribute("message", new Message("Successfully Registered ", "Successfully-Done"));
			return "signup";

		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("user", user);
			session.setAttribute("message",
					new Message("Something Went Wrong Please Check " + e.getMessage(), "Alert-danger"));
			return "signup";

		}

	}

	@RequestMapping(value="/signin",method=RequestMethod.GET)
	public String CustomeLogin(Model model) {
		model.addAttribute("title", "Login Page");
		return "login";

	}
	
	@RequestMapping(value="/loginerror",method=RequestMethod.GET)
	public String LoginError(Model model) {
		model.addAttribute("title", "Login Error_Page");
		return "loginerror";

	}
}
