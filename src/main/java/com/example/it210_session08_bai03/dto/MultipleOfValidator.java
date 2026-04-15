package com.example.it210_session08_bai03.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfValidator implements ConstraintValidator<MultipleOf, Long> {
    private long multiplier;

    @Override
    public void initialize(MultipleOf constraintAnnotation) {
        this.multiplier = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value > 0 && value % multiplier == 0;
    }
}
