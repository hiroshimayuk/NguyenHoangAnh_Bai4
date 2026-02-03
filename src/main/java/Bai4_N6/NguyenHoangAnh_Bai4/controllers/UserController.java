package Bai4_N6.NguyenHoangAnh_Bai4.controllers;

import Bai4_N6.NguyenHoangAnh_Bai4.entities.User;
import Bai4_N6.NguyenHoangAnh_Bai4.services.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class UserController {
 private final UserService userService;

 @GetMapping("login")
 public String login() {
 return "user/login";
 }

 @PostMapping("login")
 public String handleLogin(String username, String password, HttpSession session, Model model) {
 User user = userService.findByUsername(username);
 if (user != null && userService.verifyPassword(password, user.getPassword())) {
 session.setAttribute("user", user);
 return "redirect:/books";
 }
 model.addAttribute("error", "Invalid username or password");
 return "user/login";
 }

 @GetMapping("register")
 public String register(Model model) {
 model.addAttribute("user", new User());
 return "user/register";
 }

 @PostMapping("register")
 public String handleRegister(@Valid @ModelAttribute User user, BindingResult result, Model model) {
 if (result.hasErrors()) {
 return "user/register";
 }
 userService.save(user);
 return "redirect:/login";
 }

 @GetMapping("logout")
 public String logout(HttpSession session) {
 session.removeAttribute("user");
 return "redirect:/";
 }
}