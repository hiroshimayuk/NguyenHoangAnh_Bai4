package Bai4_N6.NguyenHoangAnh_Bai4.validators;

import Bai4_N6.NguyenHoangAnh_Bai4.validators.annotations.ValidUsername;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidUsernameValidator implements ConstraintValidator<ValidUsername, String> {
 @Override
 public boolean isValid(String username, ConstraintValidatorContext context) {
 return true;
 }
}
