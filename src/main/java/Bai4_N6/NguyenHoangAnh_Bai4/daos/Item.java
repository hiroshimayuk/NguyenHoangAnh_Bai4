package Bai4_N6.NguyenHoangAnh_Bai4.daos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {
 private Long bookId;
 private String bookName;
 private Double price;
 private int quantity;
}
