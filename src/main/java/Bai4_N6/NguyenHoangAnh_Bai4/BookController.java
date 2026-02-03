package Bai4_N6.NguyenHoangAnh_Bai4;

import Bai4_N6.NguyenHoangAnh_Bai4.daos.Item;
import Bai4_N6.NguyenHoangAnh_Bai4.entities.Book;
import Bai4_N6.NguyenHoangAnh_Bai4.services.BookService;
import Bai4_N6.NguyenHoangAnh_Bai4.services.CartService;
import Bai4_N6.NguyenHoangAnh_Bai4.services.CategoryService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
 private final BookService bookService;
 private final CategoryService categoryService;
 private final CartService cartService;
 
 @GetMapping
 public String showAllBooks(
 Model model,
 @RequestParam(defaultValue = "0") Integer pageNo,
 @RequestParam(defaultValue = "20") Integer pageSize,
 @RequestParam(defaultValue = "id") String sortBy) {
 model.addAttribute("books", bookService.getAllBooks(pageNo, pageSize, sortBy));
 model.addAttribute("currentPage", pageNo);
 model.addAttribute("categories", categoryService.getAllCategories());
 model.addAttribute("totalPages", bookService.getAllBooks(pageNo, pageSize, sortBy).size() / pageSize);
 return "book/list";
 }
 
 @GetMapping("/search")
 public String searchBooks(
 Model model,
 @RequestParam String keyword) {
 var searchResults = bookService.searchBooks(keyword);
 model.addAttribute("books", searchResults);
 model.addAttribute("categories", categoryService.getAllCategories());
 model.addAttribute("keyword", keyword);
 model.addAttribute("currentPage", 0);
 model.addAttribute("totalPages", 0);
 return "book/list";
 }
 
 @GetMapping("/add")
 public String showAddForm(Model model) {
 model.addAttribute("book", new Book());
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/add";
 }
 
 @PostMapping("/add")
 public String addBook(@Valid @ModelAttribute Book book, BindingResult result, Model model) {
 if (result.hasErrors()) {
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/add";
 }
 if (book.getCategory() == null || book.getCategory().getId() == null) {
 result.rejectValue("category", "error.category", "Please select a category");
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/add";
 }
 var category = categoryService.getCategoryById(book.getCategory().getId()).orElse(null);
 if (category == null) {
 result.rejectValue("category", "error.category", "Invalid category");
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/add";
 }
 book.setCategory(category);
 bookService.addBook(book);
 return "redirect:/books";
 }
 
 @GetMapping("/edit/{id}")
 public String showEditForm(@PathVariable Long id, Model model) {
 model.addAttribute("book", bookService.getBookById(id).orElse(null));
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/edit";
 }
 
 @PostMapping("/edit")
 public String updateBook(@Valid @ModelAttribute Book book, BindingResult result, Model model) {
 if (result.hasErrors()) {
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/edit";
 }
 if (book.getCategory() == null || book.getCategory().getId() == null) {
 result.rejectValue("category", "error.category", "Please select a category");
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/edit";
 }
 var category = categoryService.getCategoryById(book.getCategory().getId()).orElse(null);
 if (category == null) {
 result.rejectValue("category", "error.category", "Invalid category");
 model.addAttribute("categories", categoryService.getAllCategories());
 return "book/edit";
 }
 book.setCategory(category);
 bookService.updateBook(book);
 return "redirect:/books";
 }
 
 @GetMapping("/delete/{id}")
 public String deleteBook(@PathVariable Long id) {
 bookService.deleteBookById(id);
 return "redirect:/books";
 }
 
 @PostMapping("/add-to-cart")
 public String addToCart(HttpSession session,
 @RequestParam long id,
 @RequestParam String name,
 @RequestParam double price,
 @RequestParam(defaultValue = "1") int quantity) {
 var cart = cartService.getCart(session);
 cart.addItems(new Item(id, name, price, quantity));
 cartService.updateCart(session, cart);
 return "redirect:/books";
 }
}