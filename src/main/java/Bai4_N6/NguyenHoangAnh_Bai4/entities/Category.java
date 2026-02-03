package Bai4_N6.NguyenHoangAnh_Bai4.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.Hibernate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "category")
public class Category {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 @Column(name = "id")
 private Long id;
 
 @NotBlank(message = "Category name cannot be blank")
 @Size(min = 2, max = 50, message = "Category name must be between 2 and 50 characters")
 @Column(name = "name", length = 50, nullable = false)
 private String name;
 
 @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
 @ToString.Exclude
 private List<Book> books = new ArrayList<>();
 
 @Override
 public boolean equals(Object o) {
 if (this == o) return true;
 if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
 Category category = (Category) o;
 return getId() != null && Objects.equals(getId(), category.getId());
 }
 
 @Override
 public int hashCode() {
 return getClass().hashCode();
 }
}