package com.ra.session10.validator;

import com.ra.session10.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueUsernameValidator implements ConstraintValidator<UniqueUsername, String> {
    @Autowired
    private CustomerService customerService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext constraintValidatorContext) {
        return username != null && !customerService.checkUsernameExist(username) ;
    }
    // Giả sử bạn có một service để kiểm tra username

}
