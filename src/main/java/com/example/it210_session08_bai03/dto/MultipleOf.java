package com.example.it210_session08_bai03.dto;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOf {
    long value() default 10000; // Mặc định là 10,000
    String message() default "Số tiền phải là bội số của {value}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
