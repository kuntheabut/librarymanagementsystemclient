package com.example.librarymanagementsystemclient;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Controller
public class WebController {

	private final LiveMessageService liveMessageService;
	private final RabbitProperties rabbitProperties;

	public WebController(LiveMessageService liveMessageService, RabbitProperties rabbitProperties) {
		this.liveMessageService = liveMessageService;
		this.rabbitProperties = rabbitProperties;
	}

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("messages", liveMessageService.getRecentMessages());
		model.addAttribute("exchange", rabbitProperties.exchange());
		model.addAttribute("routingKey", rabbitProperties.routingKey());
		model.addAttribute("queue", rabbitProperties.queue());
		return "index";
	}

	@GetMapping("/books.html")
	public String books() {
		return "books";
	}

	@GetMapping("/borrow.html")
	public String borrow() {
		return "borrow";
	}

	@GetMapping("/borrowed.html")
	public String borrowed() {
		return "borrowed";
	}

	@GetMapping("/contact.html")
	public String contact() {
		return "contact";
	}

	@GetMapping("/login.html")
	public String login() {
		return "login";
	}

	@GetMapping("/register.html")
	public String register() {
		return "register";
	}

	@GetMapping("/profile.html")
	public String profile() {
		return "profile";
	}

	@GetMapping("/forgot-password.html")
	public String forgotPassword() {
		return "forgot-password";
	}

	@GetMapping("/error")
	public String error() {
		return "error";
	}

	@GetMapping(path = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	@ResponseBody
	public SseEmitter stream() {
		return liveMessageService.subscribe();
	}
}