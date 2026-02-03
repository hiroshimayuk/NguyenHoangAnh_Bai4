package Bai4_N6.NguyenHoangAnh_Bai4.repositories;

import Bai4_N6.NguyenHoangAnh_Bai4.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<User, Long> {
 User findByUsername(String username);
}