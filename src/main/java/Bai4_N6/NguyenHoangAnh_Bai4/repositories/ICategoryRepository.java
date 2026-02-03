package Bai4_N6.NguyenHoangAnh_Bai4.repositories;
import Bai4_N6.NguyenHoangAnh_Bai4.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ICategoryRepository extends 
JpaRepository<Category, Long> {
}
