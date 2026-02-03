package Bai4_N6.NguyenHoangAnh_Bai4.services;

import Bai4_N6.NguyenHoangAnh_Bai4.entities.User;
import Bai4_N6.NguyenHoangAnh_Bai4.constants.Provider;
import Bai4_N6.NguyenHoangAnh_Bai4.repositories.IUserRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import java.util.Objects;

@Service
@Slf4j
public class UserService {
 @Autowired
 private IUserRepository userRepository;
 
 private String hashPassword(String password) {
 return Objects.hash(password) + "";
 }
 
 @Transactional(isolation = Isolation.SERIALIZABLE, rollbackFor = {Exception.class, Throwable.class})
 public void save(User user) {
 user.setPassword(hashPassword(user.getPassword()));
 userRepository.save(user);
 }
 
 public User findByUsername(String username) {
 return userRepository.findByUsername(username);
 }
 
 public boolean verifyPassword(String rawPassword, String hashedPassword) {
 return hashPassword(rawPassword).equals(hashedPassword);
 }
 public void saveOauthUser(String email, @NotNull String username) {
 if(userRepository.findByUsername(username) != null)
 return;
 var user = new User();
 user.setUsername(username);
 user.setEmail(email);
 user.setPassword(hashPassword(username));
 user.setProvider(Provider.GOOGLE.value);
 userRepository.save(user);
 }
}