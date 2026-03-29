package com.smart.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.Contact;
import com.smart.entities.User;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserRepository UserRepo;

	@Autowired
	private ContactRepository ContactRepo;

	@ModelAttribute
	public void AddCommonData(Model model, Principal principle) {

		// The principal is the currently logged in user.we retrieve the unique identity
		// of entity class

		String userName = principle.getName();
		System.out.println("USER nAME " + userName);

		User UserDetails = this.UserRepo.getuserByName(userName);
		System.out.println("User Details  " + UserDetails);

		model.addAttribute("UserDetails", UserDetails);

	}

	@RequestMapping("/index")
	public String dashboard(Model model) {

		model.addAttribute("title", "User-Dasboard");
		System.out.println("Userrrrrrrrrrrrrr");
		return "normal/user_dashboard.html";

	}

	// Add Contact Form
	@RequestMapping(value = "/add-contact", method = RequestMethod.GET)
	public String AddContactForm(Model model) {
		model.addAttribute("title", "Add_Contact Form");
		model.addAttribute("contact", new Contact());
		return "normal/add_contact_form";
	}

	/* @RequestMapping(value = "/process-contact", method = RequestMethod.POST) */
	@PostMapping("/process-contact")
	public String processconatct(@ModelAttribute Contact contact, Principal principle) {

		try {
			String UName = principle.getName();
			User user = UserRepo.getuserByName(UName);

			// processing and uploading file

			contact.setUser(user);

			user.getContacts().add(contact);

			this.UserRepo.save(user);

		} catch (Exception e) {

			System.out.println("Exception " + e.getMessage());
			e.printStackTrace();

		}
		return "normal/add_contact_form";

	}

	@RequestMapping(value = "/ShowContact", method = RequestMethod.GET)
	public String ViewContact() {

		List<Contact> ContactList = this.ContactRepo.findAll();

		System.out.println("Contact List " + ContactList);

		return "View-contact";

	}

}
