package Bai4_N6.NguyenHoangAnh_Bai4.services;

import Bai4_N6.NguyenHoangAnh_Bai4.entities.Book;
import Bai4_N6.NguyenHoangAnh_Bai4.repositories.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(isolation = Isolation.SERIALIZABLE,
 rollbackFor = {Exception.class, Throwable.class})
public class BookService {
 private final IBookRepository bookRepository;
 
 public List<Book> getAllBooks(Integer pageNo, 
 Integer pageSize, 
 String sortBy) {
 return bookRepository.findAllBooks(pageNo, pageSize, sortBy);
 }
 
 public Optional<Book> getBookById(Long id) {
 return bookRepository.findById(id);
 }
 
 public void addBook(Book book) {
 bookRepository.save(book);
 }
 
 public void updateBook(Book book) {
 Book existingBook = bookRepository.findById(book.getId())
 .orElse(null);
 Objects.requireNonNull(existingBook).setTitle(book.getTitle());
 existingBook.setAuthor(book.getAuthor());
 existingBook.setPrice(book.getPrice());
 existingBook.setCategory(book.getCategory());
 bookRepository.save(existingBook);
 }
 
 public void deleteBookById(Long id) {
 bookRepository.deleteById(id);
 }
 
 public List<Book> searchBooks(String keyword) {
 return bookRepository.searchBooks(keyword);
 }
}
